package org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.*;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.decoy.*;

public interface Hardware {

    default DcMotorEx getDcMotorEx(String name) {
        return getDcMotorEx(name,true);
    }

    default DcMotorEx getDcMotorEx(String name, boolean enabled) {
        return enabled ? (DcMotorEx) FataMain.getCurrentOpMode()
                .hardwareMap.dcMotor.get(name) : new DecoyDcMotorEx();
    }

    default PidMotor getPidMotor(String name){
        return getPidMotor(name, true);
    }
    default PidMotor getPidMotor(String name, boolean enabled) {
        return enabled ?  new PidMotor((DcMotorEx) FataMain.getCurrentOpMode().hardwareMap.dcMotor.get(name)) :
                new PidMotor(new DecoyDcMotorEx());
    }

    default Servo getServo(String name) {
        return getServo(name,true);
    }

    default Servo getServo(String name, boolean enabled) {
        return enabled ? FataMain.getCurrentOpMode()
                .hardwareMap.servo.get(name) : new DecoyServo();
    }

    default CRServo getCRServo(String name) {
        return getCRServo(name,true);
    }

    default CRServo getCRServo(String name, boolean enabled) {
        return enabled ? FataMain.getCurrentOpMode()
                .hardwareMap.crservo.get(name) : new DecoyCRServo();
    }

    default DigitalChannel getDigitalChannel(String name) {
        return getDigitalChannel(name,true);
    }

    default DigitalChannel getDigitalChannel(String name, boolean enabled) {
        return enabled ? FataMain.getCurrentOpMode()
                .hardwareMap.digitalChannel.get(name) : new DecoyDigitalChannel();
    }

    default Limelight3A getLimelight() {
        return getLimelight(true);
    }

    default Limelight3A getLimelight(boolean enabled) {
        return enabled ? FataMain.getCurrentOpMode()
                .hardwareMap.get(Limelight3A.class, "lamlam") : DecoyLimelight3A.create();
    }

    default NormalizedColorSensor getSnesor(String name) {
        return getSnesor(name, true);
    }

    default NormalizedColorSensor getSnesor(String name, boolean enabled) {
        return enabled ? (NormalizedColorSensor) FataMain.getCurrentOpMode()
                .hardwareMap.colorSensor.get(name) : new DecoyNormalizedColourSensor() {
        };
    }

}
