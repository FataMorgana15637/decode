package org.firstinspires.ftc.teamcode.fataopmode.api.opmode;

import com.qualcomm.robotcore.hardware.Gamepad;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.talaop.TalaOpConstants;

public class GamepadInputs implements DriveVectorInputs {
    private final Gamepad gamepad;

    public GamepadInputs(Gamepad gamepad) {
        this.gamepad = gamepad;
    }

    @Override
    public float x() {
        return -gamepad.left_stick_x;
    }

    @Override
    public float y() {
        return -gamepad.left_stick_y;
    }

    @Override
    public float rot() {
        return -gamepad.right_stick_x;
    }

//    @Override
    public boolean slow() {
        return gamepad.right_trigger > TalaOpConstants.slowModeThreshold;
    }
}
