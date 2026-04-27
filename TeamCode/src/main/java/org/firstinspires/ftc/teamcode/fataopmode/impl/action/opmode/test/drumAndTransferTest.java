package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;


public class drumAndTransferTest extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        CRServo drumL = hardwareMap.crservo.get("drumL"), drumR = hardwareMap.crservo.get("drumR");
        DcMotor transfer = hardwareMap.dcMotor.get("transfer");
        DcMotor intake = hardwareMap.dcMotor.get("intake");
        waitForStart();
        while(!isStopRequested()){
            drumR.setPower(gamepad1.left_stick_x);
            drumL.setPower(gamepad1.left_stick_x);
            intake.setPower(gamepad1.left_stick_x);

            if (gamepad1.left_bumper){
                transfer.setPower(-0.3);
            }

            if (gamepad1.right_bumper){
                transfer.setPower(BallyConstants.transferTransferSpeed);
            }

        }
    }
}
