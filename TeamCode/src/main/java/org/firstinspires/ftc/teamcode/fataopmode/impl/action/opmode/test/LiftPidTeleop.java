package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.arcrobotics.ftclib.controller.PIDFController;
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import java.util.ArrayList;
import java.util.List;

//@TeleOp
//@Configurable
public class LiftPidTeleop extends LinearOpMode {
    public static int target = 308; // 430 for 5.2:1, 308 for 3.7:1
    double maxLift = 372;
    double minLift = 0;
    double power = 0;
    List<Double> times = new ArrayList<>();


    boolean timerRunning = false;
    double startTime = 0;
    double elapsedTime = 0;
    public static double maxPower = 1;
    public static double minPower = -1;


    @Override
    public void runOpMode() {
        DcMotor motor = hardwareMap.dcMotor.get("motor1");
        DcMotor motor2 = hardwareMap.dcMotor.get("motor2");

        motor2.setDirection(DcMotorSimple.Direction.REVERSE);
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);


        waitForStart();

        while (!isStopRequested() ) {
            if (gamepad1.cross && !timerRunning) {
                power = 1;
                timerRunning = true;
                startTime = getRuntime();
            }

            if (gamepad1.circle) {
                power = minPower;
            }

            if (motor.getCurrentPosition() >= maxLift) {
                power = 0;

                if (timerRunning) {
                    elapsedTime = getRuntime() - startTime;
                    times.add(elapsedTime);
                    timerRunning = false;
                }
            }

            if (gamepad1.square){
                motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            }
//            if (motor.getCurrentPosition() <= minLift) {
//                power = 0;
//            }

            motor.setPower(power);
            motor2.setPower(power);


            telemetry.addData("Lift Position", motor.getCurrentPosition());
            telemetry.addData("Power", power);
            telemetry.addData("Time to max", elapsedTime);
            telemetry.addData("timer runing", timerRunning);
            if (times != null) telemetry.addData("avg time", times.stream().mapToDouble(Double :: doubleValue).average().orElse(0.0));
            telemetry.update();
        }

    }
}
