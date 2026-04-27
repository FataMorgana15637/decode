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
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.PidMotor;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.Subsystem;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.LamlamConstents;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachConstants;


import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants.*;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;

public class YuriSubsystem extends Subsystem {
    private boolean isEnabled = true;

    private DcMotorEx shooter;
    private DcMotorEx shooterTwo;
    private PidMotor pidMotor;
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

    private Vector shooterToGoalVector = new Vector();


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
        pidMotor = getPidMotor("shooter");
        pidMotor.setPidCoeff(bigP, bigI, bigD, bigF, BigTolerance);
        pidMotor.setSeconderyPidCoeff(pidfCoefficients, 1);
        pidMotor.setFloat();
//        resetExtrapolationMap();
    }

    @Override
    public void opModeInit()  {

    }

    @Override
    public void update() {
        hoodUpdate().schedule();
        motorUpdate().schedule();
        shooterPose = getShooterPose();
        shooterToGoalVector.setOrthogonalComponents(FataMain.getGoalPos().getX() - shooterPose.getX(), FataMain.getGoalPos().getY() - shooterPose.getY());
        goalDist = getGoalDist(shooterPose);
        FataMain.getTelemetry().addData("goal Shooter dist", goalDist);

        pidMotor.accelTo(target);
        calcHood = calcHoodAngle(goalDist);
        calcVelocity = calcMotorVelocity(goalDist);
        FataMain.getTelemetry().addData("auto velocity", calcHood);
        FataMain.getTelemetry().addData("auto hood", calcVelocity);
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

            current = shooter.getVelocity();
            lilPid = Math.abs(target - current) < YuriConstants.maxError;
//            lilPid = true;



            double bigUpdate = bigPidfController.calculate(current);
            bigUpdate = Math.abs(bigPidfController.getPositionError()) > BigTolerance ? bigUpdate : 0.0;

            double lilUpdate = littlePidfController.calculate(current);
//            lilUpdate = Math.abs(littlePidfController.getPositionError()) > lilTolerance ? lilUpdate : 0.0;

            shooter.setPower(lilPid ? lilUpdate : bigUpdate);
            shooterTwo.setPower(lilPid ? lilUpdate : bigUpdate);
//            FataMain.getTelemetry().addData("yuriBigUpdate", bigUpdate);
//            FataMain.getTelemetry().addData("yuriLILUpdate", lilUpdate);
            FataMain.getTelemetry().addData("yuriCurrentVelocity", current);
            FataMain.getTelemetry().addData("yuriTarget", target);
            FataMain.getTelemetry().addData("is ready", yuri().isInVelocity());
            FataMain.getTelemetry().addData("is in positon", littlePidfController.getPositionError());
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

    public void setVelocityTarget(double target) {
        this.target = target;
    }

    public boolean isInVelocity() {
        boolean near = goalDist < 105;
        return Math.abs(littlePidfController.getPositionError()) <= (near ? shootToleranceNear : shootToleranceFar);
    }
    public boolean isALmostInVelocity(double tolerance){
        return   Math.abs(littlePidfController.getPositionError()) >= tolerance;
    }

    private Pose getShooterPose(){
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
        double clippedDist = Range.clip(goalDist, 41.1, 99);
        InterpLUT interpLUTFar = new InterpLUT();
        interpLUTFar.add(120.5, 2100);
        interpLUTFar.add(127, 2150);
        interpLUTFar.add(137, 2200);
        interpLUTFar.add(145, 2250);
        interpLUTFar.add(153.7, 2300);
        interpLUTFar.createLUT();

        InterpLUT interpLUTClose = new InterpLUT();
        interpLUTClose.add(40, 1400);
        interpLUTClose.add(47, 1500);
        interpLUTClose.add(53, 1550);
        interpLUTClose.add(60, 1550);
        interpLUTClose.add(71, 1550);
        interpLUTClose.add(80, 1550);
        interpLUTClose.createLUT();

//
        return Range.clip(goalDist > 105 ?
                interpLUTFar.get(Range.clip(goalDist, farMinDist ,farMaxDist)) :
                interpLUTClose.get(Range.clip(goalDist, 40.1 ,79.9)), 0, 2300);
    }

    private double calcHoodAngle(double goalDist){
        InterpLUT interpLUTFar;
        interpLUTFar = new InterpLUT();
        interpLUTFar.add(120.5, 0.46);
        interpLUTFar.add(127, 0.44);
        interpLUTFar.add(137, 0.44);
        interpLUTFar.add(145, 0.44);
        interpLUTFar.add(153.7, 0.44);
        interpLUTFar.createLUT();

        InterpLUT interpLUTClose;
        interpLUTClose = new InterpLUT();
        interpLUTClose.add(40, 0.2);
        interpLUTClose.add(47, 0.3);
        interpLUTClose.add(53, 0.33);
        interpLUTClose.add(60, 0.33);
        interpLUTClose.add(71, 0.33);
        interpLUTClose.add(80, 0.33);
        interpLUTClose.createLUT();

        return Range.clip(goalDist > 105 ?
                interpLUTFar.get(Range.clip(goalDist, farMinDist ,farMaxDist)) :
                interpLUTClose.get(Range.clip(goalDist, 40.1 ,79.9)),
                hoodMinTicks, hoodMaxTicks);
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