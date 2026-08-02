package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

//@TeleOp
//@Configurable
public class OffseasonSwerveTest extends LinearOpMode {
    public static double motorPower = 0.0, servoPos = 0.5;

    @Override
    public void runOpMode() {
        DcMotor motor = hardwareMap.dcMotor.get("motor");
        Servo servo = hardwareMap.servo.get("servo");

        motor.setDirection(DcMotorSimple.Direction.FORWARD);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        servo.setDirection(Servo.Direction.FORWARD);

        waitForStart();

        while (!isStopRequested()) {
            motor.setPower(motorPower);
            servo.setPosition(servoPos);
        }
    }
}
