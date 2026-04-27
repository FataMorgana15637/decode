package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach;

import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class YuriachConstants {
    public static double imuP = 0.0075 , imuI = 0.095, imuD = 0.0008, imuF = 0.0;

    public static int leftLimit = 100;
    public static int rightLimit = -100;
    public static double i = (110.0 /24.0)*(32.0 /52.0);
    public static double turnsPer360 = 8192*i;//7822.22; //8192

    public static double imuTolerance = 0.1;

    public static double distanceTolorance = 0.0;
    public static double angleVelocityMultiplier = 0.0;

    public static double maxDeg = 285;
    public static double minDeg = -64;

    public static double maxPower = 1;

    public static double blueX = 12,

    blueY = 135, redX = 132, redY = 135;

    public static double imuLamlamTolerance = 4;
}
