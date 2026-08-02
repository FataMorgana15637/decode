package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri;

import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class YuriConstants {
    //hood
    public static double hoodClosed = 0.2;
    public static double AhoodNear = 0.32;
    public static double AhoodFar = 0.35;
    public static double hoodSee = 0.3;
    public static double hoodAuto = 0.3;
    public static double hoodMaxTicks = 0.55;
    public static double hoodMinTicks = 0.2;
    public static double hoodDebug = -1;


    public static double hoodMinInDeg = 57.12;//32.88;
    public static double hoodMaxInDeg = 78.94;//11.06;

    //motors
    public static double bigP = 0.0025, bigI = 0, bigD = 0, bigF = 0.00035, BigTolerance = 20;
    public static double lilP = 0.00000005, lilI = 0, lilD = 0.0, lilF = 0.00036 , lilTolerance = 20;


    public static double farBigP = 0.0035, farBigI = 0, farBigD = 0, farBigF = 0.0004, farBigTolerance = 20;
    public static double farLilP = 0.0000001, farLilI = 0, farLilD = 0.0, farLilF = 0.0003825 , farLilTolerance = 20;

    public static double constantVelocity = 1450,
            AnearVelocity = 1750,
            AfarVelocity = 2070,
            autoVelocity = 1700,
            stopVelocity = 0.0;
    public static double maxError = 70;
    public static double shootToleranceNear = 90;
    public static double shootToleranceFar = 60;

    public static double limit = 1600;
    public static double wheelRadius = 0.0381; //in meter

    //droids stuff
    public static double PASS_THROUGH_POINT_RADIUS = 5;
    public static double SCOUR_HIGHT = 29;
    public static double SCORE_ANGLE =  Math.toRadians(-30);
    public static double BtestVelocity = 0.0;
    public static double BhoodTest = 0.0;
    public static double farMinDist = 125.1;
    public static double farMaxDist = 159.9;
    public static double nearMinDist = 41.1;
    public static double nearMaxDist = 99.9;

    public static double g = 9.80665;
    public static double trajAngle = Math.toRadians(-30);
    public static double goalHight = 0.95;
    public static double shooterHight = 0.24644;
    public static double verticalDiff = goalHight - shooterHight;
    public static double minHoodAngle = Math.toRadians(0.0);
    public static double maxHoodAngle = Math.toRadians(26.0);
}
