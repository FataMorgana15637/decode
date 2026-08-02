package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp
@Configurable
public class PredictiveBreakingTestV1 extends LinearOpMode {
    public static double additon = 0.1;
    public static double incremant = 0.05;
    public static double tolerence = 5;

    // kg vars
    private double kg = 0;
    private double maxKg = 0;
    private double minKg = 0;
    private int startPose = 0;
    private double maxPose = 0;
    private int lastPose = 0;

    // predictive breaking Vars
    private double minVelocityUp = 50;
    private double minVelocityDown = 0;
    private double ka = 0;
    private double goodKa = 0;
    private double velocity = 0;
    private double velovityIncreament = 500;
    private double velocityTolerence = 50;
    private double distance = 0;
    private double counts = 0;
    private boolean isFinished = false;




    @Override
    public void runOpMode() throws InterruptedException {
        DcMotorEx motor = (DcMotorEx) hardwareMap.dcMotor.get("motor1");
//        DcMotorEx motor2 = (DcMotorEx) hardwareMap.dcMotor.get("motor2");

        motor.setDirection(DcMotorSimple.Direction.REVERSE);
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        waitForStart();
        startPose = motor.getCurrentPosition();
        while (!isStopRequested()){
            if (!isFinished) {


                for (double power = 0; power < 1; power += incremant) {
                    motor.setPower(power);
//                motor2.setPower(power);
                    sleep(250);
                    int currentPose = motor.getCurrentPosition();

                    if (currentPose - startPose > tolerence) {
                        maxKg = power;
                        minVelocityUp = motor.getVelocity();
                        break;
                    }
                }
                motor.setPower(maxKg + 0.1);
                sleep(500);
                minKg = maxKg;
                lastPose = motor.getCurrentPosition();
                for (double power = 0; power < 1; power -= incremant) {
                    motor.setPower(power);
//                motor2.setPower(power);
                    sleep(250);
                    int currentPose = motor.getCurrentPosition();

                    if (Math.abs(currentPose - lastPose) < tolerence) {
                        minKg = power;
                        minVelocityDown = motor.getVelocity();
                        break;
                    }
                    lastPose = currentPose;
                }
            }
            isFinished = true;
            kg = (minKg+maxKg)/2;
            motor.setPower(kg);
            while(!gamepad1.square){
                motor.setPower(0);
            }

            maxPose = motor.getCurrentPosition();
            telemetry.addData("pos", motor.getCurrentPosition());
            telemetry.addData("max", maxPose);
            telemetry.update();
            while (!gamepad1.circle){}
            motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//            motor2.setPower(kg);
            for (double velocity = minVelocityUp; velocity < 2780; velocity += velovityIncreament) {
                motor.setPower(1);
//                motor2.setPower(1);
                int currentPose = motor.getCurrentPosition();
                while (Math.abs(motor.getVelocity() - velocity) > velocityTolerence || Math.abs(currentPose - maxPose) > tolerence) {
                    motor.setPower(1);
                    currentPose = motor.getCurrentPosition();
//                    motor2.setPower(1);
                }
                lastPose = motor.getCurrentPosition();
                motor.setPower(-1);
//                motor2.setPower(1);
                while (!(Math.abs(motor.getVelocity() - velocity) < velocityTolerence)) {
                    motor.setPower(-1);
                }
                currentPose = motor.getCurrentPosition();
                distance  = currentPose - lastPose;
                ka = ((velocity*velocity)/distance)/2;

                counts ++;
                goodKa = (ka + goodKa)/counts;
                while (motor.getCurrentPosition() > tolerence){
                    motor.setPower(-0.4);
                }

            }
            telemetry.addData("ka", goodKa);
        }}
}
