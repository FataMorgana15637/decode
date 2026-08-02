package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

//@TeleOp
public class DifferentialOpMode extends LinearOpMode {
    DcMotor r;
    DcMotor l;

    @Override
    public void runOpMode() throws InterruptedException {
        double a = 0.0;
        double b = 0.0;

        r = hardwareMap.dcMotor.get("r");
        l = hardwareMap.dcMotor.get("l");

        waitForStart();

        while (!isStopRequested()) {
            a = -gamepad1.left_stick_y;
            b = -gamepad1.right_stick_y;

            r.setPower(a + b);
            l.setPower(a - b);
        }
    }
}

