package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive;


import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.geometry.Pose;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;

@Configurable
public class DriveConstants {
    public static double CLIMB_POWER = 0.0;
    public static double blueX = 135;
    public static double blueY = 9;
    public static double redX = 9;
    public static double redY = 9;
    public static Pose resetBlue = new Pose(blueX, blueY);
    public static Pose resetRed = new Pose(redX, redY);
}
