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
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachConstants.*;

public class YuriachSubsystem implements Subsystem {
    private static final YuriachSubsystem yuriachSubsystem = new YuriachSubsystem();

    private YuriachSubsystem() {}

    private boolean isEnabeld = false;
    private CRServo spinny;
    private CRServo spinnyTwo;
    private DcMotorEx inhaler;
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
        spinny = getCRServo("spinny", false);
        spinnyTwo = getCRServo("spinnyTwo", false);
        inhaler = getDcMotorEx("inhaler");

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

        if (FataMain.getCurrentOpMode().getType() == OpModeType.TELEOP || lookForGoal) {
            setTarget(() -> getDegreesToGoal(FataMain.getAllianceColor()));
        }
        else {
//            setTarget(() -> FataMain.getAllianceColor() == AllianceColor.BLUE ?
//                    (Math.toDegrees(Math.atan((Math.abs(145 - drive().getY()))/
//                            (Math.abs(72 - drive().getX()))))) :
//                    180 - (Math.toDegrees(Math.atan((Math.abs(145 - drive().getY()))/
//                            (Math.abs(72 - drive().getX())))))
//            );
            setTarget(() -> FataMain.getAllianceColor() == AllianceColor.BLUE ?
                    (Math.toDegrees(Math.atan((Math.abs(145 - drive().getY()))/
                            (Math.abs(72 - drive().getX()))))) :
                    180 - (Math.toDegrees(Math.atan((Math.abs(145 - drive().getY()))/
                            (Math.abs(72 - drive().getX())))))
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
//
            minInBot = minDeg + (revs * 360);//Math.toDegrees(drive().pose.getHeading());
            maxInBot = maxDeg + (revs * 360);//Math.toDegrees(drive().pose.getHeading());



            if (isFixing) {
                lamlamOffset = lamlam().getYuriachError();
            }

            imuPidfController.setSetPoint(Range.clip((getTargetHeading() -(revs * 360)  - drive().getHeading()), minInBot, maxInBot));
            if (lamlamOffset > 0.5 && isFixing) lamlamOffset += lamlamOffset;
//            FataMain.getTelemetry().addData("lamalm", lamlamOffset);
//            FataMain.getTelemetry().addData("is fixing", isFixing);
            FataMain.getTelemetry().addData("yuriach target", getTargetHeading() + revs*360);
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
//            FataMain.getTelemetry().addData("is in psoition", Math.abs(imuPidfController.getPositionError()) < imuTolerance && lamlam().see());
//            FataMain.getTelemetry().addData("getTargetHeading", getTargetHeading());
////            FataMain.getTelemetry().addData("YuriachIMUTarget", targetHeading.get());
//            FataMain.getTelemetry().addData("yuriach imu error", imuPidfController.getPositionError());
//            FataMain.getTelemetry().addData("imuPos", imuHeading);
//          FataMain.getTelemetry().addData("ImuUpdate", imuUpdate);
        });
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
        return deg + Math.toDegrees(drive().getHeading()) + revs * 360;

    }

    public double getTurns() {
        return -inhaler.getCurrentPosition();
    }

    public double getDegreesToGoal(AllianceColor allianceColor) {
//        if (allianceColor == AllianceColor.BLUE) {
//            return 180 - (Math.toDegrees(Math.atan((Math.abs(blueY - drive().getY()))/(Math.abs(blueX - drive().getX())))));
//        }
//        return (Math.toDegrees(Math.atan((Math.abs(redY - drive().getY()))/(Math.abs(redX - drive().getX())))));
        if (allianceColor == AllianceColor.BLUE) {
            return 180 - (Math.toDegrees(Math.atan((Math.abs(blueY - drive().getY()))/(Math.abs(blueX - drive().getX())))));
        }
        return (Math.toDegrees(Math.atan((Math.abs(redY - drive().getY()))/(Math.abs(redX - drive().getX())))));

    }

    public void resetImu(){
        inhaler.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        inhaler.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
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