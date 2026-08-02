package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;

//@TeleOp
public class Yuri extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        DcMotor shooter = hardwareMap.dcMotor.get("shooter");
        DcMotor shooterTwo = hardwareMap.dcMotor.get("shooterTwo");
        DcMotor transfer = hardwareMap.dcMotor.get("drumTransfer");
        CRServo drumOne = hardwareMap.crservo.get("drumOne");
        CRServo drumTwo = hardwareMap.crservo.get("drumTwo");
        transfer.setDirection(DcMotorSimple.Direction.REVERSE);
        shooterTwo.setDirection(DcMotorSimple.Direction.REVERSE);
        waitForStart();
        while (!isStopRequested()){
            if (gamepad1.square){
                shooter.setPower(0.7);
                shooterTwo.setPower(0.7);
                transfer.setPower(-0.6);
            }else {
                shooterTwo.setPower(0);
                shooter.setPower(0);
                transfer.setPower(0);
            }
            if (gamepad1.right_bumper){
                drumTwo.setPower(0.3);
                drumOne.setPower(0.3);
            }else {
                drumOne.setPower(0);
                drumTwo.setPower(0);
            }
         }
        }
    }

