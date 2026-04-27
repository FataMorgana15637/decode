package org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.*;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.decoy.*;

public abstract class Subsystem implements Hardware {
    public abstract void hardwareInit();

    public abstract void opModeInit();

    public abstract void update();

    public abstract void stop();

    public boolean isEnabled(){
        return Enabled;
    };

    public Subsystem disable(){
        Enabled = false;
        return this;
    }

    protected boolean Enabled = true;

}
