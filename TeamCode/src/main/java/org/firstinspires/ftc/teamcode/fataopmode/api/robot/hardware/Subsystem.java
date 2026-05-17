package org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.*;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.decoy.*;

public interface Subsystem {
    void hardwareInit();

    void opModeInit();

    void update();

    void stop();

    boolean isEnabled();

    default DcMotorEx getDcMotorEx(String name) {
        return getDcMotorEx(name, isEnabled());
    }

    default DcMotorEx getDcMotorEx(String name, boolean enabled) {
        return enabled ? (DcMotorEx) FataMain.getCurrentOpMode()
                .hardwareMap.dcMotor.get(name) : new DecoyDcMotorEx();
    }

    default Servo getServo(String name) {
        return getServo(name, isEnabled());
    }

    default Servo getServo(String name, boolean enabled) {
        return enabled ? FataMain.getCurrentOpMode()
                .hardwareMap.servo.get(name) : new DecoyServo();
    }

    default CRServo getCRServo(String name) {
        return getCRServo(name, isEnabled());
    }

    default CRServo getCRServo(String name, boolean enabled) {
        return enabled ? FataMain.getCurrentOpMode()
                .hardwareMap.crservo.get(name) : new DecoyCRServo();
    }

    default DigitalChannel getDigitalChannel(String name) {
        return getDigitalChannel(name, isEnabled());
    }

    default DigitalChannel getDigitalChannel(String name, boolean enabled) {
        return enabled ? FataMain.getCurrentOpMode()
                .hardwareMap.digitalChannel.get(name) : new DecoyDigitalChannel();
    }

    default Limelight3A getLimelight() {
        return getLimelight(isEnabled());
    }

    default Limelight3A getLimelight(boolean enabled) {
        return enabled ? FataMain.getCurrentOpMode()
                .hardwareMap.get(Limelight3A.class, "lamlam") : DecoyLimelight3A.create();
    }

    default NormalizedColorSensor getSnesor(String name) {
        return getSnesor(name, isEnabled());
    }

    default NormalizedColorSensor getSnesor(String name, boolean enabled) {
        return enabled ? (NormalizedColorSensor) FataMain.getCurrentOpMode()
                .hardwareMap.colorSensor.get(name) : new DecoyNormalizedColourSensor() {
        };
    }

}
