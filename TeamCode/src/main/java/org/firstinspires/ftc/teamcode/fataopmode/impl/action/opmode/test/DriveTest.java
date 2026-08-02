package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

//@TeleOp
public class DriveTest extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException{
        DcMotor lb = hardwareMap.dcMotor.get("lb");
        DcMotor lf = hardwareMap.dcMotor.get("lf");
        DcMotor rb = hardwareMap.dcMotor.get("rb");
        DcMotor rf = hardwareMap.dcMotor.get("rf");
        lb.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        lf.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rb.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rf.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        while (!isStopRequested()) {
            if (gamepad1.left_bumper){
                lb.setPower(1);
            }else {
                lb.setPower(0);
            }
            if (gamepad1.left_trigger > 0.3){
                lf.setPower(1);
            }else {
                lf.setPower(0);
            }

            if (gamepad1.right_bumper){
                rb.setPower(1);
            }else {
                rb.setPower(0);
            }
            if (gamepad1.right_trigger > 0.3){
                rf.setPower(1);
            }else {
                rf.setPower(0);
            }
        }
    }
}
