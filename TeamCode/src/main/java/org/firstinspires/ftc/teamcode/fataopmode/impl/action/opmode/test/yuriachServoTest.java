package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.action.YuriachActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.GamepadFactory.button;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;

public class yuriachServoTest extends FataOpMode {
    @Override
    protected void onInit(){
        yuriach().resetImu();

    }
    @Override
    protected void onGoGoGo(){
        yuriach().resetImu();

        button(() -> gamepad1.triangle).whenPressed(() -> YuriachActions.setTarget(() -> 0.0));
        button(() -> gamepad1.cross).whenPressed(() -> YuriachActions.setTarget(() -> 90.0));

    }
}
