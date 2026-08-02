package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.R;

@TeleOp
public class gilboaDrive extends LinearOpMode {
    private DcMotor rf;
    private DcMotor lf;
    private DcMotor rb;
    private DcMotor lb;
    private IMU imu;
    private IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
            RevHubOrientationOnRobot.LogoFacingDirection.UP, RevHubOrientationOnRobot.UsbFacingDirection.BACKWARD
    ));


    private double y;
    private double x;
    private double rx;
    private double rotX;
    private double rotY;
    private double botHeading;
    private double den;

    @Override
    public void runOpMode() throws InterruptedException {
        rf = hardwareMap.dcMotor.get("rf");
        lf = hardwareMap.dcMotor.get("lf");
        rb = hardwareMap.dcMotor.get("rb");
        lb = hardwareMap.dcMotor.get("lb");
        imu = hardwareMap.get(IMU.class, "imu");

        imu.initialize(parameters);
        rf.setDirection(DcMotorSimple.Direction.FORWARD);
        rb.setDirection(DcMotorSimple.Direction.FORWARD);
        lb.setDirection(DcMotorSimple.Direction.REVERSE);
        lf.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();
        while (!isStopRequested()) {
            botHeading = -imu.getRobotYawPitchRollAngles().getYaw();
            y = -gamepad1.left_stick_y;
            x = gamepad1.left_stick_x;
            rx = gamepad1.right_stick_x;
            rotX = x * Math.cos(Math.toRadians(botHeading)) - y * Math.sin(Math.toRadians(botHeading));
            rotY = x * Math.sin(Math.toRadians(botHeading)) + y * Math.cos(Math.toRadians(botHeading));
            telemetry.addData("yaw", botHeading);
            telemetry.update();

            rotX = rotX * 1.1;

            den = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(rx), 1);

            if (gamepad1.share) imu.resetYaw();
            lf.setPower((rotY + rotX + rx) / den);
            lb.setPower((rotY - rotX + rx) / den);
            rf.setPower((rotY - rotX - rx) / den);
            rb.setPower((rotY + rotX - rx) / den);

            if (gamepad1.cross) {
                lf.setPower(1);
            }
            if (gamepad1.circle) {
                lb.setPower(1);
            }
            if (gamepad1.square) {
                rf.setPower(1);
            }
            if (gamepad1.triangle) {
                rb.setPower(1);
            }

        }
    }
}