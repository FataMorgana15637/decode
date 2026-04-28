package org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware;

import com.arcrobotics.ftclib.controller.PIDController;
import com.arcrobotics.ftclib.controller.PIDFController;
import com.qualcomm.robotcore.hardware.*;
import com.qualcomm.robotcore.hardware.configuration.typecontainers.MotorConfigurationType;

public class PidMotor {
    private final DcMotorEx motor;

    private boolean isOverridePower = false;
    private boolean seconderySwitch = false;
    private boolean isOverridePositon = false;
    private double overridePositon = 0.0;
    private double target = 0.0;
    private double tolorance = 0.0;
    private double p = 0.0;
    private double i = 0.0;
    private double d = 0.0;
    private double f = 0.0;

    private double scndTolorance = 0.0;
    private double scndP = 0.0;
    private double scndI = 0.0;
    private double scndD = 0.0;
    private double scndF = 0.0;


    PIDFController pidController;
    PIDFController seconderyPidController;
    public PidMotor(DcMotorEx motor){
        this.motor = motor;
    }


    public void setPidCoeff(PIDFCoefficients pidCoefficients , double tolorance){
        pidController = new PIDFController(
                pidCoefficients.p,
                pidCoefficients.i,
                pidCoefficients.d,
                pidCoefficients.f
        );
        this.p = pidCoefficients.p;
        this.i = pidCoefficients.i;
        this.d = pidCoefficients.d;
        this.f = pidCoefficients.f;
        this.tolorance = tolorance;
    }


    public void setPidCoeff(double p , double i, double d, double f, double tolerance){
        pidController = new PIDFController(
                p,
                i,
                d,
                f
        );
        this.p = p;
        this.i = i;
        this.d = d;
        this.f = f;
        this.tolorance = tolerance;
    }


    public void setSeconderyPidCoeff(PIDFCoefficients pidCoefficients , double tolorance){
        seconderyPidController = new PIDFController(
                pidCoefficients.p,
                pidCoefficients.i,
                pidCoefficients.d,
                pidCoefficients.f
        );
        scndP = pidCoefficients.p;
        scndI= pidCoefficients.i;
        scndD = pidCoefficients.d;
        scndF = pidCoefficients.f;
        scndTolorance = tolorance;
    }


    public void setSeconderyPidCoeff(double p , double i, double d, double f, double tolerance){
        seconderyPidController = new PIDFController(
                p,
                i,
                d,
                f
        );
        scndP = p;
        scndI= i;
        scndD = d;
        scndF = f;
        scndTolorance = tolerance;
    }

    public void setPositon(double position){
        isOverridePositon = true;
        overridePositon = position;
    }

    public void setTarget(double target){
        isOverridePower = true;
        this.target = target;
    }

    public void setPidSwitch(boolean customSwitch){
           seconderySwitch = customSwitch; // if true secondery
    }



    public void update(){
        if (isOverridePower) return;

        PIDFController pidController;
        pidController = seconderySwitch? seconderyPidController : this.pidController;
            pidController.setP(p);
            pidController.setI(i);
            pidController.setD(d);
            pidController.setF(f);
            pidController.setTolerance(tolorance);
            pidController.setSetPoint(target);
            double update = pidController.calculate(isOverridePositon? overridePositon : motor.getCurrentPosition());
            update = Math.abs(pidController.getPositionError()) > tolorance ? update : 0.0;
            motor.setPower(update);
    }

    public void accelTo(double target){
        PIDFController pidController;
        this.target = target;
        pidController = seconderySwitch? seconderyPidController : this.pidController;
            pidController.setP(p);
            pidController.setI(i);
            pidController.setD(d);
            pidController.setF(f);
        pidController.setTolerance(tolorance);
        pidController.setSetPoint(target);
        double update = pidController.calculate(isOverridePositon? overridePositon : motor.getCurrentPosition());
        motor.setPower(update);
    }

    public void setFloat(){
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    public void Brake(){
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void reverse(){
        motor.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void forward(){
        motor.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void setPower(double power){
        motor.setPower(power);
        isOverridePower = true;
    }
}
