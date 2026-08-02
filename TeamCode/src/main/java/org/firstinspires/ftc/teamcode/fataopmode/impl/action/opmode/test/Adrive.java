package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;


//@TeleOp
public class Adrive extends LinearOpMode {

    private DcMotor frontLeftMotor;
    private DcMotor backLeftMotor;
    private DcMotor frontRightMotor;
    private DcMotor backRightMotor;
    private DcMotor intake;
    private DcMotor yuri;
    private DcMotor yuri2;
    private DcMotor transfer;
    private CRServo drumOne;
    private CRServo drumTwo;
    private boolean intakeS = true;

    @Override
    public void runOpMode() throws InterruptedException {
        DcMotor frontLeftMotor = hardwareMap.dcMotor.get("lf");
        DcMotor backLeftMotor = hardwareMap.dcMotor.get("lb");
        DcMotor frontRightMotor = hardwareMap.dcMotor.get("rf");
        DcMotor backRightMotor = hardwareMap.dcMotor.get("rb");
        intake = hardwareMap.dcMotor.get("inhaler");
        yuri = hardwareMap.dcMotor.get("shooter");
        yuri2 = hardwareMap.dcMotor.get("shooterTwo");
        transfer = hardwareMap.dcMotor.get("drumTransfer");
        drumOne = hardwareMap.crservo.get("drumOne");
        drumTwo = hardwareMap.crservo.get("drumTwo");

        frontRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        backRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        yuri2.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();
        if (isStopRequested()) return;
        while (opModeIsActive()) {
            double y = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x * 1.1;
            double rx = -gamepad1.right_stick_x;

            double denomiator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
            double frontLeftPower = (y + x + rx) / denomiator;
            double backLeftPower = (y - x + rx) / denomiator;
            double frontRightPower = (y - x - rx) / denomiator;
            double backRightPower = (y + x - rx) / denomiator;

            frontLeftMotor.setPower(frontLeftPower);
            frontRightMotor.setPower(frontRightPower);
            backLeftMotor.setPower(backLeftPower);
            backRightMotor.setPower(backRightPower);

            if (gamepad1.right_trigger > 0.3) {
                yuri();
            } else {
                yuriOff();
            }

            if (gamepad1.triangle) {
                if (intakeS) {
                    intake();
                    intakeS = false;
                } else {
                    intake.setPower(0);
                    intake.setPower(0);
                    intakeS = true;
                }
            }

            if (gamepad1.left_bumper) {
                drum();
            } else {
                drumOff();
            }

            if (gamepad1.cross) {
                yuri.setPower(1);
                yuri2.setPower(1);
            }
        }
    }

    private void yuri() {
        yuri.setPower(0.8);
        yuri2.setPower(0.8);
        intake.setPower(-0.5);
        transfer.setPower(1);
        drum();
    }

    private void yuriOff() {
        yuri.setPower(0);
        yuri2.setPower(0);
        intake.setPower(0);
        drumTwo.setPower(0);
        drumOne.setPower(0);
        transfer.setPower(0);
    }

    private void intake() {
        intake.setPower(-1);
        transfer.setPower(-0.3);
    }

    private void intakeOff() {
        intake.setPower(0);
    }

    private void drum() {
        drumOne.setPower(0.5);
        drumTwo.setPower(0.5);
        intake.setPower(-1);
    }

    private void drumOff() {
        drumOne.setPower(0);
        drumTwo.setPower(0);
        intake.setPower(0);
    }
}
