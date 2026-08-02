package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.GamepadFactory.button;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions.inhale;

//@TeleOp
public class see extends FataOpMode {

    @Override
    protected void onGoGoGo() {
        super.onGoGoGo();

        button(() -> gamepad1.triangle)
                .whenPressed(() -> IntakeActions.chew())
                .create().schedule();
    }
}
