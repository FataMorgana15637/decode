package org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

import java.util.List;

public class MotorGroup {

    private List<DcMotorEx> motors;

    public MotorGroup(List<DcMotorEx> motors) {
        this.motors = motors;
    }

    public void setMotors(List<DcMotorEx> motors) {
        this.motors = motors;
    }

    public void setPower(double power) {
        for (DcMotorEx motor : motors) {
            motor.setPower(power);
        }
    }

    public int getPositon() {
        int sum = 0;
        for (DcMotorEx motor : motors) {
            sum += motor.getCurrentPosition();
        }
        return sum / motors.size();
    }

    public double getVelocity() {
        double sum = 0;
        for (DcMotorEx motor : motors) {
            sum += motor.getVelocity();
        }
        return sum / motors.size();
    }

    public double getVelocity(AngleUnit angleUnit){
        double sum = 0;
        for (DcMotorEx motor : motors) {
            sum += motor.getVelocity(angleUnit);
        }
        return sum / motors.size();
    }


}
