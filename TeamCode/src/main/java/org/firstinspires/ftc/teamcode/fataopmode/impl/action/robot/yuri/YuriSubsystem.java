package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri;

import com.arcrobotics.ftclib.controller.PIDFController;
import com.arcrobotics.ftclib.util.InterpLUT;
import com.pedropathing.geometry.Pose;
import com.pedropathing.math.Vector;
import com.qualcomm.robotcore.hardware.*;
import com.qualcomm.robotcore.util.Range;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.Subsystem;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.LamlamConstents;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachConstants;


import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants.*;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;

public class YuriSubsystem implements Subsystem {
    private boolean isEnabled = true;

    private DcMotorEx shooter;
    private DcMotorEx shooterTwo;
    private VoltageSensor robotBattery;

    PIDFController bigPidfController = new PIDFController(
            bigP,
            bigI,
            bigD,
            bigF
    );

    PIDFController littlePidfController = new PIDFController(
            lilP,
            lilI,
            lilD,
            lilF
    );

    PIDFController farBigPidController = new PIDFController(
            farBigP,
            farBigI,
            farBigD,
            farBigF
    );

    PIDFController farLittlePidContreller = new PIDFController(
            farLilP,
            farLilI,
            farLilD,
            farLilF
    );

    private double current = 0;
    private double target = 0;
    private double power = 0;
    private boolean lilPid = false;

    private double hoodServoPose = 0.0;
    private double flywheelVelocity = 0.0;
    private double ballVelocity = 0.0;
    private double hoodPoseV = 0.0;
    private double ballVelocityV = 0.0;
    private double[] velocityArray = new double[] {0.0, 0.0};

    private Servo hood;
    private HoodPos hoodPos = HoodPos.CLOSED;

    private double flywheelSpeed = 0;
    private double hoodAngle = 0;

    private double goalDist = 0.0;

    private double calcHood = 0.0;
    private double calcVelocity = 0.0;
    private Pose shooterPose = new Pose(0,0,0);
    private boolean far = false;

    private Vector shooterToGoalVector = new Vector();

    private YuriMode currentMode = YuriMode.MANUEL;


//    public ExtrapolationMap extrapolationMap = new ExtrapolationMap()
//            .put(hoodMinInDeg, hoodMinTicks)
//            .put(hoodMaxInDeg, hoodMaxTicks); //deg, tick


    private static final YuriSubsystem yuriSubsystem = new YuriSubsystem();

    public static YuriSubsystem yuri() {
        return yuriSubsystem;
    }

    @Override
    public void hardwareInit() {
        shooter = getDcMotorEx("shooter");
        shooterTwo = getDcMotorEx("shooterTwo");
        hood = getServo("hood");
        shooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooter.setDirection(DcMotorSimple.Direction.FORWARD);
        shooterTwo.setDirection(DcMotorSimple.Direction.REVERSE);
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shooterTwo.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        robotBattery = FataMain.getCurrentOpMode().hardwareMap.voltageSensor.iterator().next();
        power = 0;
//        resetExtrapolationMap();
    }

    @Override
    public void opModeInit()  {
        shooter.setPower(0);
        shooterTwo.setPower(0);
        target = 0;
    }

    @Override
    public void update() {
        if (currentMode == YuriMode.AUTO){
            setVelocityTarget(getCalcVelocity());
            setHoodPos(HoodPos.AUTO);
        }

        hoodUpdate().schedule();
        motorUpdate().schedule();

        shooterPose = getShooterPose();

        shooterToGoalVector.setOrthogonalComponents(FataMain.getGoalPos().getX() - shooterPose.getX(), FataMain.getGoalPos().getY() - shooterPose.getY());
        goalDist = getGoalDist(shooterPose);
        FataMain.getTelemetry().addData("goal Shooter dist", goalDist);


        calcHood = calcHoodAngle(goalDist);
        calcVelocity = calcMotorVelocity(goalDist);
//        FataMain.getTelemetry().addData("auto velocity", calcHood);
//        FataMain.getTelemetry().addData("auto hood", calcVelocity);
//        FataMain.getTelemetry().addData("rpm", p/28*60);
//        FataMain.getTelemetry().addData("calc", 0.0000043337 * Math.pow(goalDist, 3) - 0.00562219 * Math.pow(goalDist, 2) + 6.22724 * goalDist + 1311.97387);
    }

    @Override
    public void stop() {}

    @Override
    public boolean isEnabled() {
        return isEnabled;
    }

    private Action hoodUpdate() {
        return simply(() -> {
            hood.setPosition(Range.clip(hoodDebug == -1 ? hoodPos.pos.get() : hoodDebug, hoodMinTicks, hoodMaxTicks));
//            FataMain.getTelemetry().addData("hoodTarget")
        });
    }

    private Action yuriUpdate(){
    return Action.empty();
    }

    private Action motorUpdate() {
        return simply(() -> {
            bigPidfController.setP(bigP);
            bigPidfController.setI(bigI);
            bigPidfController.setD(bigD);
            bigPidfController.setF(bigF);
            bigPidfController.setTolerance(BigTolerance);
            bigPidfController.setSetPoint(target);

            littlePidfController.setP(lilP);
            littlePidfController.setI(lilI);
            littlePidfController.setD(lilD);
            littlePidfController.setF(lilF);
            littlePidfController.setTolerance(lilTolerance);
            littlePidfController.setSetPoint(target);


            farLittlePidContreller.setP(farLilP);
            farLittlePidContreller.setI(farLilI);
            farLittlePidContreller.setD(farLilD);
            farLittlePidContreller.setF(farLilF);
            farLittlePidContreller.setTolerance(farLilTolerance);
            farLittlePidContreller.setSetPoint(target);

            farBigPidController.setP(farBigP);
            farBigPidController.setI(farBigI);
            farBigPidController.setD(farBigD);
            farBigPidController.setF(farBigF);
            farBigPidController.setTolerance(farBigTolerance);
            farBigPidController.setSetPoint(target);

            current = shooter.getVelocity();
            lilPid = Math.abs(target - current) < YuriConstants.maxError;
            far = goalDist > 120;
//            lilPid = true;



            double bigUpdate = bigPidfController.calculate(current);
            bigUpdate = Math.abs(bigPidfController.getPositionError()) > BigTolerance ? bigUpdate : 0.0;

            double lilUpdate = littlePidfController.calculate(current);

            double farLilUpdate = farLittlePidContreller.calculate(current);
            double farBigUpdate = farBigPidController.calculate(current);

            double closeUpdate = lilPid ? lilUpdate : bigUpdate;
            double farUpdate = lilPid ? farLilUpdate : farBigUpdate;

            double power = far? farUpdate : closeUpdate;
            shooter.setPower(power);
            shooterTwo.setPower(power);

            FataMain.getTelemetry().addData("yuriBigUpdate", bigUpdate);
            FataMain.getTelemetry().addData("yuriLILUpdate", lilUpdate);
            FataMain.getTelemetry().addData("yuriCurrentVelocity", current);
            FataMain.getTelemetry().addData("yuriTarget", target);
//            FataMain.getTelemetry().addData("is ready", yuri().isInVelocity());
//            FataMain.getTelemetry().addData("is in positon", littlePidfController.getPositionError());
            FataMain.getTelemetry().addData("is little", lilPid);
        });
    }

    public HoodPos getHoodPos() {
        return hoodPos;
    }

    public void setHoodPos(HoodPos hoodPos) {
        this.hoodPos = hoodPos;
    }

    public double getTarget() {
        return target;
    }

    public void setMode(YuriMode mode){
        currentMode = mode;
    }

    public void setVelocityTarget(double target) {
        this.target = target;
    }

    public boolean isInVelocity() {
        boolean near = goalDist < 120;
        return Math.abs(littlePidfController.getPositionError()) <= (near ? shootToleranceNear : shootToleranceFar);
    }

    public boolean isInVelocity(double velocity){
        return Math.abs(velocity - shooter.getVelocity()) < lilTolerance;
    }
    public boolean isALmostInVelocity(double tolerance){
        return   Math.abs(littlePidfController.getPositionError()) >= tolerance;
    }



    public Pose getShooterPose(){
        double theta = drive().getHeading(); //drive().getHeading();
        double x = drive().getX() - LamlamConstents.left * Math.sin(theta);
        double y = drive().getY() + LamlamConstents.left * Math.cos(theta);
        return new Pose(x, y, yuriach().getCurrentHeading());
    }
    private double getGoalDist(Pose shooterPose){
        if (FataMain.getAllianceColor() == AllianceColor.RED)
            return Math.sqrt(Math.pow(YuriachConstants.redX - shooterPose.getX(), 2) + Math.pow(YuriachConstants.redY - shooterPose.getY(), 2));
        if (FataMain.getAllianceColor() == AllianceColor.BLUE)
            return Math.sqrt(Math.pow(YuriachConstants.blueX - shooterPose.getX(), 2) + Math.pow(YuriachConstants.blueY - shooterPose.getY(), 2));
        return 0;
    }
//
    private double calcMotorVelocity(double goalDist){
//        return FataMain.getAllianceColor() == AllianceColor.BLUE?
        //Range.clip(-0.25974 * Math.pow(goalDist, 2)+37.79221* goalDist + 438.96104 , 0, 2500):
//        double clippedDist = Range.clip(goalDist, 41.1, 99);
        InterpLUT interpLUTFar = new InterpLUT();
        interpLUTFar.add(125, 1920);
        interpLUTFar.add(130, 1935);
        interpLUTFar.add(140, 1980);
        interpLUTFar.add(150, 2120);
        interpLUTFar.add(160, 2200);
        interpLUTFar.createLUT();

        InterpLUT interpLUTClose = new InterpLUT();
        interpLUTClose.add(51, 1470);
        interpLUTClose.add(68, 1480);
        interpLUTClose.add(75, 1590);
        interpLUTClose.add(88.5, 1650);
        interpLUTClose.add(97, 1700);
        interpLUTClose.add(113, 1800);
        interpLUTClose.createLUT();

        InterpLUT blueInterpLUTClose = new InterpLUT();
        blueInterpLUTClose.add(51, 1470);
        blueInterpLUTClose.add(68, 1480);
        blueInterpLUTClose.add(75, 1590);
        blueInterpLUTClose.add(81.2, 1620);
        blueInterpLUTClose.add(88.5, 1650);
        blueInterpLUTClose.add(97, 1850);
        blueInterpLUTClose.add(113, 1850);
        blueInterpLUTClose.createLUT();

        InterpLUT actualClose = FataMain.getAllianceColor() == AllianceColor.RED? interpLUTClose : blueInterpLUTClose;
//
        double power = Range.clip(goalDist > 120? interpLUTFar.get(Range.clip(goalDist, farMinDist, farMaxDist))
                : actualClose.get(Range.clip(goalDist, 51.1, 112.9)), 0, 2300);
        return power;
    }

    private double calcHoodAngle(double goalDist){
        InterpLUT interpLUTFar;
        interpLUTFar = new InterpLUT();
        interpLUTFar.add(125, 0.33);
        interpLUTFar.add(130, 0.32);
        interpLUTFar.add(140, 0.315);
        interpLUTFar.add(150, 0.315);
        interpLUTFar.add(160, 0.32);
        interpLUTFar.createLUT();

        InterpLUT interpLUTClose;
        interpLUTClose = new InterpLUT();
        interpLUTClose.add(51, 0.2);
        interpLUTClose.add(68, 0.23);
        interpLUTClose.add(75, 0.31);
        interpLUTClose.add(88.5, 0.32);
        interpLUTClose.add(97, 0.325);
        interpLUTClose.add(113, 0.33);
        interpLUTClose.createLUT();


        InterpLUT blueInterpLUTClose;
        blueInterpLUTClose = new InterpLUT();
        blueInterpLUTClose.add(51, 0.2);
        blueInterpLUTClose.add(68, 0.23);
        blueInterpLUTClose.add(75, 0.31);
        blueInterpLUTClose.add(81.2, 0.31);
        blueInterpLUTClose.add(88.5, 0.32);
        blueInterpLUTClose.add(97, 0.32);
        blueInterpLUTClose.add(113, 0.32);
        blueInterpLUTClose.createLUT();


        InterpLUT actualClose = FataMain.getAllianceColor() == AllianceColor.RED? interpLUTClose : blueInterpLUTClose;
//
        double power = Range.clip(goalDist > 120? interpLUTFar.get(Range.clip(goalDist, farMinDist, farMaxDist))
                : actualClose.get(Range.clip(goalDist, 51.1, 112.9)), 0, 2300);

        return power;
    }
    public double getCalcHood(){
        return calcHood;
    }

    public double getCalcVelocity(){
        return calcVelocity;
    }

    public void setPower(double power) {
        shooter.setPower(power);
        shooterTwo.setPower(power);

    }


    public double getGoalDist(){
        return goalDist;
    }

    private double InchToMeter(double inch){
        return inch * 0.0254;
    }

    private double calcHoodAngleTemp(double goalDist){
        return Math.atan(2 * verticalDiff / goalDist - Math.tan(Math.toDegrees(trajAngle)));
    }

    private double calcBallVelocity(double hoodAngle, double goalDist){
        return Math.sqrt(g * goalDist * goalDist / (2 * Math.pow(Math.cos(hoodAngle), 2) * (goalDist * Math.tan(hoodAngle) - verticalDiff)));
    }

    private double[] calcVelcoityComp(double ballVelocity, double hoodAngle, double goalDist){
        Vector velocity = drive().getVelocity();
        double theta = velocity.getTheta() - shooterToGoalVector.getTheta();
        double radiel = -Math.cos(theta) * velocity.getMagnitude();
        double tanginel = Math.sin(theta) * velocity.getMagnitude();
        double time = goalDist/(ballVelocity * Math.cos(hoodAngle));
        double vx = goalDist/time + radiel;
        vx = Math.sqrt(vx*vx + tanginel*tanginel);
        double vy = ballVelocity * Math.sin(hoodAngle);
        double hoodAngleV =  Math.atan(vy/vx);
        double distanceV = vx * time;
        double ballVelocityV = Math.sqrt(g*distanceV * distanceV/(2*Math.pow(Math.cos(hoodAngleV), 2) * (distanceV*Math.tan(hoodAngleV) - verticalDiff)));
        double yuriachOffset = Math.atan(tanginel/vx);
        return new double[] {ballVelocityV,hoodAngleV, Math.toDegrees(yuriachOffset)};
    }

    private Action shootercalc(){
        return simply(() -> {
            shooterPose = getShooterPose();
            goalDist = InchToMeter(getGoalDist());
            hoodAngle = calcHoodAngleTemp(goalDist);
            ballVelocity = calcBallVelocity(hoodAngle, goalDist);
            velocityArray = calcVelcoityComp(ballVelocity, hoodAngle, goalDist);
            hoodAngle = velocityArray[1];
            ballVelocity = velocityArray[0];
            flywheelVelocity = ballToFlywheelVelocity(ballVelocity);
            hoodServoPose = angleToServo(hoodAngle);
        });
    }

    private double getVelocityYuriachOffset(){
        return velocityArray[2];
    }


    private double ballToFlywheelVelocity(double ballVelocity){
        return 0/*formula */;
    }

    private double angleToServo(double angle){
        return (angle - minHoodAngle)/(maxHoodAngle - minHoodAngle);
    }



}