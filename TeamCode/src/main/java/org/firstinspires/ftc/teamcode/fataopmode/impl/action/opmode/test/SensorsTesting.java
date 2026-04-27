package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DigitalChannel;

public class SensorsTesting extends LinearOpMode {
    @Override
    public void runOpMode() {
        DigitalChannel input = hardwareMap.digitalChannel.get("lazor");
        waitForStart();

        while (!isStopRequested()) {
            long startTime = System.currentTimeMillis();
            telemetry.addData("lazor", input.getState());
            telemetry.addData("loop time", System.currentTimeMillis() - startTime);
            telemetry.update();
        }
    }
}
