package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.HoodPos;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.delay;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.GamepadFactory.button;

public class hoodTest extends FataOpMode {

    @Override
    protected void onInit() {
        super.onInit();
    }

    @Override
    protected void onGoGoGo() {
        super.onGoGoGo();

        button(() -> gamepad1.cross)
                .whenPressed(() ->
                        YuriActions.setHood(HoodPos.CLOSED)
                                .then( delay(1000))
                                .then(YuriActions.setHood(HoodPos.NEAR))
                                .then( delay(1000))
                                .then(YuriActions.setHood(HoodPos.FAR)))
                .create().schedule();
    }
}
