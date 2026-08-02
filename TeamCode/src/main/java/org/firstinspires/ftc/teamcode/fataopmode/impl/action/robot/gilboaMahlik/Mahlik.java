package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.gilboaMahlik;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.Subsystem;

@Configurable
public class Mahlik implements Subsystem {
    private static final Mahlik mahlik = new Mahlik();

    private Servo mahlikServo;
    private static double target = 0;
    private boolean isEnabled = true;
    public static final Mahlik mahlik() {return mahlik;}
    @Override
    public void hardwareInit() {
        mahlikServo = getServo("mahlik");
    }

    @Override
    public void opModeInit() {

    }

    @Override
    public void update() {
        mahlikServo.setPosition(target);

    }

    @Override
    public void stop() {

    }

    @Override
    public boolean isEnabled() {
        return isEnabled;
    }

    public void setTarget(double target){
        this.target = target;
    }
}

