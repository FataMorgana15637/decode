package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.talaop;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.Actions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.CarouselMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.parking.ParkingPos;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.HoodPos;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

import java.util.function.Supplier;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.*;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.GamepadFactory.button;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.parking.ParkingSubsystem.parking;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;

@TeleOp
public class TalaOpFirstComp extends FataOpMode {
    int i = 0;
    public double pos = BallyConstants.slotTwo;
    boolean da = true;
    private boolean autoDrive = false;
    private Supplier<PathChain> driveToPark;

    @Override
    protected void onInit() {
        super.onInit();
        autoDrive = false;

        // yuriach().lookForGoal = true;

        driveToPark = () -> drive().addPath(
        new BezierLine(drive().getPose(), FataMain.getAllianceColor() == AllianceColor.BLUE ?
                        TalaOpConstants.posiPosBlue : TalaOpConstants.posiPosRed))
                .setLinearHeadingInterpolation(drive().getHeading(), Math.toRadians(152))
                 .setTranslationalConstraint(0.4)
                .setTValueConstraint(0.99)
                .setTimeoutConstraint(1000)
                .build();
 }

    @Override
    protected void onInitLoop() {
        super.onInitLoop();
//        FataMain.getTelemetry().addData("deg", yuriach().encoderTicksToDeg(yuriach().getTurns()));
//        FataMain.getTelemetry().addData("drum", bally().drumToDegrees(bally().getCurrentTurn()));
    }

    @Override
    protected void onGoGoGo() {
        super.onGoGoGo();

//        yuriach().resetImu();
//        bally().resetEncoder();
        //yuriach().lookForGoal = true;
        drive().startTeleOpDrive();
        drive().setPose(drive().getLastPos());

                button(() -> gamepad1.circle)
                .whenPressed(() -> IntakeActions.spit().also(simply(() -> IntakeConstants.intakeActionStop = true)))
                .whenReleased(() -> IntakeActions.chew())
                .create().schedule();

        button(() -> gamepad1.triangle)
                .whenPressed(() ->
                        BallyActions.setMode(CarouselMode.INTAKE)
                                .also(simply(() -> IntakeConstants.intakeActionStop = false))
                                .then(Actions.intakeTransferAction()))
                .create().schedule();


        button(() -> gamepad1.left_bumper)
                .whenPressed(() ->
                        simply(() -> IntakeConstants.intakeActionStop = true)
                                .then(IntakeActions.constansSpeed())
                                .then(BallyActions.setMode(CarouselMode.SHOOT))
                                .then(YuriActions.setVelocity(YuriConstants.BtestVelocity))
                                .also(YuriActions.setHood(HoodPos.TEST))
                                .then(delay(150))
                                .then(Actions.yuriTransferAction())
                ).whenReleased(() ->
                        YuriActions.setVelocity(0)
                                .also(IntakeActions.chew())
                ).create().schedule();

        button(() -> gamepad1.right_bumper)
                .whenPressed(() ->
                        simply(() -> IntakeConstants.intakeActionStop = true)
                                .then(IntakeActions.constansSpeed())
                                .then(BallyActions.setMode(CarouselMode.SHOOT))
                                .then(YuriActions.setVelocity(yuri().getCalcVelocity()))
                                .also(YuriActions.setHood(HoodPos.CALC)
//                                .then(delay(150))
                                .then(Actions.yuriTransferAction()))
                ).whenReleased(() ->
                        YuriActions.setVelocity(0)
                                .also(IntakeActions.chew())
                ).create().schedule();


        button(() -> gamepad1.cross)
                .whenPressed(() ->
                        simply(() -> IntakeConstants.intakeActionStop = true)
                                .also(IntakeActions.chew())
                                .also(BallyActions.setTarget(BallyConstants.slotTwo))
                                .also(BallyActions.setTransfer(0))
                                .also(YuriActions.setVelocity(0))
                                .also(YuriActions.setHood(HoodPos.CLOSED)))
                .create().schedule();

        button(() -> gamepad2.circle)
                .whenPressed(() -> simply(() -> autoDrive = true)
                        .then(lazy(() -> simply(() -> drive().follow(driveToPark.get()))))
                        .waitUntil(() -> !drive().isFollowing())
                        .then(delay(1000))
                        .then(simply(() -> parking().setParkingPos(ParkingPos.PARKING))))
                .create().schedule();

        //drive
        button(() -> gamepad1.share)
                .whenPressed(() -> simply(() -> drive().setHeading(Math.toRadians(180))))
                .create().schedule();

    }
    @Override
    protected void onPlayLoop() {
        super.onPlayLoop();

        if (gamepad1.dpad_left) {
            if (FataMain.getAllianceColor() == AllianceColor.BLUE) {
                drive().setPose(new Pose(134.5, 8.5, Math.toRadians(0)));
            }
            else {
                drive().setPose(new Pose(9.9,8.5,Math.toRadians(180)));
            }
        }

        if (!autoDrive) {
            if (FataMain.getAllianceColor() == AllianceColor.BLUE) {
                drive().setTeleOpDrive(
                        gamepad1.left_stick_y / (gamepad1.right_trigger > 0.3 ? 4.5 : 1),
                        gamepad1.left_stick_x / (gamepad1.right_trigger > 0.3 ? 4.5 : 1),
                        -gamepad1.right_stick_x / (gamepad1.right_trigger > 0.3 ? 4.5 : 1),
                        false
                );
            } else {
                drive().setTeleOpDrive(
                        -gamepad1.left_stick_y / (gamepad1.right_trigger > 0.3 ? 4.5 : 1),
                        -gamepad1.left_stick_x / (gamepad1.right_trigger > 0.3 ? 4.5 : 1),
                        -gamepad1.right_stick_x / (gamepad1.right_trigger > 0.3 ? 4.5 : 1),
                        false
                );
            }
            FataMain.drawCurrent();
        }
    }
}