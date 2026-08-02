package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.talaop;

import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.Actions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.YuriTransferAccureateAction;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.CarouselMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.gilboaMahlik.Mahlik;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.parking.ParkingPos;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.HoodPos;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;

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
        yuriach().lookForGoal = true;
//        FataMain.setAllianceColor(AllianceColor.RED);
//        bally().resetEncoder();
//        yuriach().resetImu();
//        drive().setPose(new Pose(30.9,134.6,Math.toRadians(-90)).mirror());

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
        FataMain.getTelemetry().addData("deg", yuriach().encoderTicksToDeg(yuriach().getTurns()));
        FataMain.getTelemetry().addData("drum", bally().drumToDegrees(bally().getCurrentTurn()));
        FataMain.getTelemetry().addData("goal" , yuriach().getTargetHeading());
        long ga = System.currentTimeMillis();
//        telemetry.addData("loop time" , System.currentTimeMillis() - ga);
//        FataMain.getTelemetry().addData("loop time" , System.currentTimeMillis() - ga);
//        FataMain.getTelemetry().addData("loop time", )
//        FataMain.getTelemetry().update();
    }

    @Override
    protected void onGoGoGo() {
        super.onGoGoGo();


//        bally().resetEncoder();
//        yuriach().resetImu();
//        drive().setPose(new Pose(30.9,135.4,Math.toRadians(-90)).mirror());
//        yuriach().resetImu();
//        bally().resetEncoder();
        yuriach().lookForGoal = false;
        drive().startTeleOpDrive();
        drive().setPose(drive().getLastPos());
        bally().setFildPattern(new boolean[] {false, true, false});

                button(() -> gamepad1.circle)
                .whenPressed(() -> IntakeActions.spit())
                .whenReleased(() -> IntakeActions.chew())
                .create().schedule();

        button(() -> gamepad1.triangle)
                .whenPressed(() ->
                        BallyActions.setMode(CarouselMode.INTAKE)
                                .also(simply(() -> IntakeConstants.intakeActionStop = false))
                                .also(YuriActions.setVelocity(YuriConstants.constantVelocity))
                                .then(Actions.intakeTransferAction()))
                .create().schedule();

        button(() -> gamepad1.left_bumper)
                .whenPressed(() ->
                        simply(() -> IntakeConstants.intakeActionStop = true)
                                .then(IntakeActions.constansSpeed())
                                .then(YuriActions.setMode(YuriMode.AUTO))
                                .then(BallyActions.setMode(CarouselMode.SHOOT))
                                .then(YuriActions.setVelocity(yuri().getCalcVelocity())
                                .also(YuriActions.setHood(HoodPos.AUTO))
//                                .then(delay(150)
                                .then(Actions.yuriTransferAction(new boolean[] {true, false, false})))
                ).whenReleased(() ->
                        YuriActions.setVelocity(0)
                                .also(IntakeActions.chew())
                ).create().schedule();

        button(() -> gamepad1.right_bumper)
                .whenPressed(() ->
                        simply(() -> IntakeConstants.intakeActionStop = true)
                                .then(IntakeActions.constansSpeed())
                                .then(BallyActions.setMode(CarouselMode.SHOOT))
                                .also(YuriActions.setMode(YuriMode.AUTO))
                                .then(YuriActions.setVelocity(yuri().getCalcVelocity()))
                                .also(YuriActions.setHood(HoodPos.CALC)
//                                .then(delay(150))
                                .then(Actions.yuriTransferAction()))
                ).whenReleased(() ->
                        YuriActions.setVelocity(0)
                                .also(IntakeActions.chew())
                                .also(YuriActions.setMode(YuriMode.MANUEL))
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

        button(() -> gamepad1.square).whenPressed(() -> YuriActions.setVelocity(YuriConstants.constantVelocity)).create().schedule();

        button(() -> gamepad2.circle)
                .whenPressed(() -> simply(() -> autoDrive = true)
                        .then(lazy(() -> simply(() -> drive().follow(driveToPark.get()))))
                        .waitUntil(() -> !drive().isFollowing())
                        .then(delay(1000))
                        .then(simply(() -> parking().setParkingPos(ParkingPos.PARKING))))
                .create().schedule();

        button(() -> gamepad1.dpad_right)
                .whenPressed(() -> BallyActions.setPower(0.5))
                .create().schedule();


//        button(() -> gamepad1.dpad_left)
//                .whenPressed(() -> simply(() -> yuriach().offset --))
//                .create().schedule();

        //drive
        button(() -> gamepad1.share)
                .whenPressed(() -> simply(() -> drive().setHeading(Math.toRadians(180))))
                .create().schedule();


    }
    @Override
    protected void onPlayLoop() {
        super.onPlayLoop();

        if (gamepad1.dpad_left ) {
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
                        gamepad1.left_stick_y / (gamepad1.left_trigger > 0.3 ? 4 : 1),
                        gamepad1.left_stick_x / (gamepad1.left_trigger > 0.3 ? 4 : 1),
                        -gamepad1.right_stick_x / (gamepad1.left_trigger > 0.3 ? 4 : 1),
                    false
                );
            } else {
                drive().setTeleOpDrive(
                        -gamepad1.left_stick_y / (gamepad1.left_trigger > 0.3 ? 2 : 1),
                        -gamepad1.left_stick_x / (gamepad1.left_trigger > 0.3 ? 2 : 1),
                        -gamepad1.right_stick_x / (gamepad1.left_trigger > 0.3 ? 2 : 1),
                        false
                );
            }
            FataMain.drawCurrent();
            FataMain.getTelemetry().addData("aliaens COlor", FataMain.getAllianceColor());
//            FataMain.getTelemetry().update();
        }
    }
}