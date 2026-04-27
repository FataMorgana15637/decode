package org.firstinspires.ftc.teamcode.fataopmode.api.opmode;

import com.pedropathing.geometry.Pose;
public enum AllianceColor {
    RED(new Pose(138,138)), BLUE(new Pose(4,138));

    private final Pose goalPos;

    AllianceColor(Pose goalPos) {
        this.goalPos = goalPos;
    }

    public Pose get() {
        return goalPos;
    }
}
