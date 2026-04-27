package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import android.media.FaceDetector;
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.delay;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.GamepadFactory.button;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;

@Configurable
@TeleOp

public class dbfbfs extends FataOpMode {
public static double p = 0;
    @Override
    protected void onGoGoGo() {
        super.onGoGoGo();
        button(() -> gamepad1.right_bumper)
                .whenPressed(() -> YuriActions.setVelocity(p)
                        .then(BallyActions.setTransfer(1))
                        .then(IntakeActions.constansSpeed()))
                .whenReleased(() -> YuriActions.setVelocity(0)
                        .then(BallyActions.setTransfer(0))
                        .then(IntakeActions.chew()))
                .create().schedule();

        button(() -> gamepad1.dpad_up)
                .whenPressed(() -> BallyActions.setTarget(BallyConstants.yuriSlotZero))
                .create().schedule();

        button(() -> gamepad1.dpad_left)
                .whenPressed(() -> BallyActions.setTarget(BallyConstants.yuriSlotOne))
                .create().schedule();

        button(() -> gamepad1.dpad_down)
                .whenPressed(() -> BallyActions.setTarget(BallyConstants.yuriSlotTwo))
                .create().schedule();

        button(() -> gamepad1.dpad_right)
                .whenPressed(() -> BallyActions.setTarget(BallyConstants.yuriSlotZero)
                        .then(delay(400))
                .then( BallyActions.setTarget(BallyConstants.yuriSlotOne))
                        .then(delay(400))
                        .then( BallyActions.setTarget(BallyConstants.yuriSlotTwo)))
                .create().schedule();



    }
}

