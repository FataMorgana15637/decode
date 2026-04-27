package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.FataRobot;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.Actions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.CarouselMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.HoodPos;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.delay;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.GamepadFactory.button;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;

//@TeleOp

public class yuriPidTestBlue extends FataOpMode {
    private static final Logger log = LoggerFactory.getLogger(yuriPidTestBlue.class);

    @Override
    protected void onInit(){
        yuriach().resetImu();
//        FataMain.setAllianceColor(AllianceColor.BLUE);
    }
    protected void onGoGoGo(){
        FataMain.setAllianceColor(AllianceColor.RED);
        drive().setPose(new Pose(30.9,135.4,Math.toRadians(-90)).mirror());//(19, 121, Math.toRadians(143)));
        yuriach().resetImu();
//        drive().setPose(new Pose(34,135,Math.toRadians(-90)));//(19, 121, Math.toRadians(143)));

        button(() -> gamepad1.triangle)
                .whenPressed(() -> YuriActions.setVelocity(YuriConstants.AnearVelocity))
                .create().schedule();
        button(() -> gamepad1.circle)
                .whenPressed(() -> YuriActions.setVelocity(1350)).create().schedule();
        button(() -> gamepad1.cross).whenPressed(() -> YuriActions.setVelocity(0)).create().schedule();
//        button(() -> g)
        button(() -> gamepad1.right_bumper).whenPressed(() ->
                        simply(() -> IntakeConstants.intakeActionStop = true)
                                .then(IntakeActions.constansSpeed())
                                .then(BallyActions.setMode(CarouselMode.SHOOT))
                                .then(YuriActions.setVelocity(yuri().getCalcVelocity()))
                                .also(YuriActions.setHood(HoodPos.CALC))
//                        .then(delay(150))
                                .then(Actions.yuriTransferAction())
        ).whenReleased(() ->
                YuriActions.setVelocity(0)
                        .also(IntakeActions.chew())
        ).create().schedule();

        button(() -> gamepad1.left_bumper).whenPressed(() ->
                        simply(() -> IntakeConstants.intakeActionStop = true)
                                .then(IntakeActions.constansSpeed())
                                .then(BallyActions.setMode(CarouselMode.SHOOT))
                                .then(YuriActions.setVelocity(YuriConstants.BtestVelocity))
                                .also(YuriActions.setHood(HoodPos.TEST))
//                        .then(delay(150))
                                .then(Actions.yuriTransferAction())
        ).whenReleased(() ->
                YuriActions.setVelocity(0)
                        .also(IntakeActions.chew())
        ).create().schedule();
        button(() -> gamepad1.square).whenPressed(() -> simply(() -> yuri().setPower(0.5))).create().schedule();
    }

}
