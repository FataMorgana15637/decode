package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.BallySlots;

public class colorsensortest extends FataOpMode {
    @Override
    protected void onPlayLoop() {
        super.onPlayLoop();
        BallySlots.ZERO.sensorUpdate();
        BallySlots.ONE.sensorUpdate();

    }
}
