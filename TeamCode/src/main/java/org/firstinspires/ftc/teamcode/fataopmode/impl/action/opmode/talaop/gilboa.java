package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.talaop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.GamepadFactory.button;

@TeleOp
public class gilboa extends FataOpMode{
    @Override
    protected void onInit(){
        super.onInit();

    }
    @Override
    protected void onGoGoGo(){
        super.onGoGoGo();
        button(() -> gamepad1.right_bumper)
            .whenPressed(() -> IntakeActions.inhale() ).whenReleased(() -> IntakeActions.chew()).create().schedule();


//        button(())
    }
}
