package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach;

import com.arcrobotics.ftclib.controller.PIDFController;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.Range;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.OpModeType;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.Subsystem;

import java.util.function.Supplier;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.Lamlam.lamlam;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachConstants.*;

public class YuriachSubsystem implements Subsystem {
    private static final YuriachSubsystem yuriachSubsystem = new YuriachSubsystem();

    private YuriachSubsystem() {}

    private boolean isEnabeld = true;
    private CRServo spinny;
    private CRServo spinnyTwo;
    private DcMotorEx shooterTwo;
//    private IMU imu;
//    private double imuHeading = 0.0;
    private double turns = 0;
    private double deg = 0;
    private Supplier<Double> targetHeading = () -> 0.0;
    private boolean isReseting = false;
    private boolean isBig = false;
    private boolean isFixing = false;
    private double lamlamError = 0.0;
    private double input = 0.0;
    private long startTime;
    private double lamlamOffset = 0.0;
    private boolean isMinus = false;
    private double lastUpdate = 0.0;
    private int revs = 0;
    private double minInBot = 0.0;
    private double maxInBot = 0.0;
    double correctHeading = 0.0;
    public double offset = 0.0;
    private double botHeading;
//    private YawPitchRollAngles yuriachOriantaions;
    public boolean lookForGoal = true;

    private final PIDFController imuPidfController = new PIDFController(
            imuP,
            imuI,
            imuD,
            imuF
    );

    public static YuriachSubsystem yuriach() {
        return yuriachSubsystem;
    }

    @Override

    public void hardwareInit() {
        spinny = getCRServo("spinny", true);
        spinnyTwo = getCRServo("spinnyTwo", true);
        shooterTwo = getDcMotorEx("shooterTwo");

//        imu = FataMain.getCurrentOpMode().hardwareMap.get(IMU.class, "imu");

//        IMU.Parameters parameters = new IMU.Parameters(
//                new RevHubOrientationOnRobot(
//                        RevHubOrientationOnRobot.LogoFacingDirection.UP,
//                        RevHubOrientationOnRobot.UsbFacingDirection.FORWARD
//                )
//        );
//
//        imu.initialize(parameters);
    }

    @Override
    public void opModeInit() {
        FataMain.getTelemetry().addData("deg", deg);
    }

    @Override
    public void update() {
        updateRotaitons();
        headingUpdate().schedule();
        FataMain.getTelemetry().addData("loo for goal", lookForGoal);

        if (FataMain.getCurrentOpMode().getType() == OpModeType.TELEOP || lookForGoal) {
            setTarget(() -> getDegreesToGoal(FataMain.getAllianceColor()));
        }
        else {
            setTarget(() -> FataMain.getAllianceColor() == AllianceColor.BLUE ?
                    (Math.toDegrees(Math.atan((Math.abs(145 - yuri().getShooterPose().getY()))
                    / (Math.abs(72 - yuri().getShooterPose().getX()))))) :
                    180 - (Math.toDegrees(Math.atan((Math.abs(145 - yuri().getShooterPose().getY()))
                            / (Math.abs(72 - yuri().getShooterPose().getX())))))
            );
        }

        isFixing = Math.abs(imuPidfController.getPositionError()) < imuLamlamTolerance;//&& lamlam().see();
        pidUpdate().schedule();
        FataMain.getTelemetry().addData("allianceColour", FataMain.getAllianceColor());
        FataMain.getTelemetry().addData("calc result", getDegreesToGoal(FataMain.getAllianceColor()));
//        FataMain.getTelemetry().addData("redx", Math.toDegrees(Math.atan(Math.abs(redX - drive().getCurrentPose().getX())/Math.abs(redY - drive().getCurrentPose().getY()))));
//        FataMain.getTelemetry().addData("pose", drive().getPose());
    }


    @Override
    public void stop() {

    }

    @Override
    public boolean isEnabled() {
        return isEnabeld;
    }

    private Action headingUpdate() {
        return simply(() -> {
//            imuHeading = imu.getRobotYawPitchRollAngles().getYaw();
            turns = getTurns();
            deg = -encoderTicksToDeg(turns);
            FataMain.getTelemetry().addData("yuriachTurns", turns);
            FataMain.getTelemetry().addData("yuriachDeg", deg);
            FataMain.getTelemetry().addData("yuria chCurrent", getCurrentHeading());
//            FataMain.getTelemetry().addData("allaince coklour", FataMain.getAllianceColor());
        });
    }

    private Action pidUpdate() {
        return simply(() -> {
            imuPidfController.setP(imuP);
            imuPidfController.setI(imuI);
            imuPidfController.setD(imuD);
            imuPidfController.setF(imuF);
            imuPidfController.setTolerance(imuTolerance);

            botHeading = getWrappedBotHeading();
            correctHeading = wrapAroundCalc(minDeg, maxDeg);

            imuPidfController.setSetPoint(correctHeading);
//            FataMain.getTelemetry().addData("lamalm", lamlamOffset);
//            FataMain.getTelemetry().addData("is fixing", isFixing);
            FataMain.getTelemetry().addData("yuriach target", wrapAroundCalc(minDeg, maxDeg));
            FataMain.getTelemetry().addData("yruiach target with lamlam", getTargetHeading() + lamlamOffset);
            FataMain.getTelemetry().addData("revs", revs);
            FataMain.getTelemetry().addData("bot", Math.toDegrees(drive().getHeading()) + revs*360);
//            FataMain.getTelemetry().addData("calculate", deg + Math.toDegrees(drive().getPose().getHeading()) + revs * 360);

            FataMain.getTelemetry().addData("min", minInBot);
            FataMain.getTelemetry().addData("max", maxInBot);


            double imuUpdate = imuPidfController.calculate(getCurrentHeading());

//            imuUpdate = Math.abs(imuPidfController.getPositionError()) > imuTolerance ?
//                     imuUpdate : 0.0;

            spinny.setPower(imuUpdate);

            spinnyTwo.setPower(imuUpdate);
            FataMain.getTelemetry().addData("yuriach imu Update value", imuUpdate);


//8192
            FataMain.getTelemetry().addData("is in psoition", Math.abs(imuPidfController.getPositionError()) < imuTolerance && lamlam().see());
            FataMain.getTelemetry().addData("getTargetHeading", getTargetHeading());
            FataMain.getTelemetry().addData("YuriachIMUTarget", targetHeading.get());
//            FataMain.getTelemetry().addData("yuriach imu error", imuPidfController.getPositionError());
//            FataMain.getTelemetry().addData("imuPos", imuHeading);
//          FataMain.getTelemetry().addData("ImuUpdate", imuUpdate);
        });
    }

    private double getWrappedBotHeading(){
        return Math.toDegrees(drive().getHeading()) + revs * 360;
    }

    private double wrapAroundCalc(double min, double max){
        double target = getTargetHeading() - getWrappedBotHeading();

        target += 360.0 * Math.round((getCurrentHeading() - target)/ 360);
//        double bestTarget = target;
//
        double bestTarget = Double.NaN;
        double bestDistance = Double.POSITIVE_INFINITY;

        for (int i = -1; i <=1; i++){
            double candidate = target + i * 360.0;
            if (candidate < min || candidate > max)
                continue;
            double distance = Math.abs(candidate - getCurrentHeading());
            if (distance < bestDistance) {
                bestDistance = distance;
                bestTarget = candidate;
            }
        }
        if (Double.isNaN(bestTarget)){
            bestTarget = (Math.abs(target - min) < Math.abs(target - max))?
                    min: max;
        }

        return bestTarget;
    }

    public void setTarget(Supplier<Double> targetHeading) {
        this.targetHeading = targetHeading;
    }

    public double getTargetHeading() {
//        return isReseting ? 0
        return targetHeading.get();
    }

    public boolean isInPosition() {
        return Math.abs(imuPidfController.getPositionError()) <= imuTolerance;
    }

    public double getCurrentHeading() {
//        return deg + Math.toDegrees(drive().getPose().getHeading()) + revs * 360;
        return deg;

    }

    public double getTurns() {
        return -shooterTwo.getCurrentPosition();
    }

    public double getDegreesToGoal(AllianceColor allianceColor) {
//        if (allianceColor == AllianceColor.BLUE) {
//            return 180 - (Math.toDegrees(Math.atan((Math.abs(blueY - drive().getY()))/(Math.abs(blueX - drive().getX())))));
//        }
//        return (Math.toDegrees(Math.atan((Math.abs(redY - drive().getY()))/(Math.abs(redX - drive().getX())))));
        if (allianceColor == AllianceColor.BLUE) {
            return 180 - (Math.toDegrees(Math.atan((Math.abs(blueY - yuri().getShooterPose().getY()))
                    / (Math.abs(blueX - yuri().getShooterPose().getX())))));
        }
        return (Math.toDegrees(Math.atan((Math.abs(redY - yuri().getShooterPose().getY()))
                / (Math.abs(redX - yuri().getShooterPose().getX())))));


//        return 120;
    }

    public void resetImu(){
        shooterTwo.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooterTwo.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public void resetTarget(){
        targetHeading = () -> 0.0;
    }

    public double encoderTicksToDeg(double encoderTicks) {
        return (encoderTicks/YuriachConstants.turnsPer360)*360;
    }

    public double getDeg() {
        return deg;
    }

    public void updateRotaitons(){
        double current = Math.toDegrees(drive().getHeading());
        if(lastUpdate > 90 && current < -90) {
            revs++;
        } else if (current > 90 && lastUpdate < -90) {
            revs--;
        }
        lastUpdate = current;
    }
}