package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DigitalChannel;


public class LazorTest extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
         DigitalChannel lazor = hardwareMap.digitalChannel.get("lazor");
        DigitalChannel lazorTwo = hardwareMap.digitalChannel.get("lazorTwo");
         waitForStart();
         while (!isStopRequested()){
             telemetry.addData("lazor", lazor.getState());
             telemetry.addData("lazor too", lazorTwo.getState());
             telemetry.update();
         }
    }
}
