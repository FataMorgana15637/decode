package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;

public class YuriachWithServosTest extends LinearOpMode {
    public static double power = 0;
    @Override
    public void runOpMode() throws InterruptedException {
        CRServo left = hardwareMap.crservo.get("left");
        CRServo right = hardwareMap.crservo.get("right");

        while (!isStopRequested()) {
            left.setPower(power);
            right.setPower(power);
        }
    }
}