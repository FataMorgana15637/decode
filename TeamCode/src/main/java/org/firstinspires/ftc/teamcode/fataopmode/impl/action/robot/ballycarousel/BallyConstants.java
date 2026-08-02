package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel;

import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class BallyConstants {
    public static double nonP = 0.003, nonI = 0.02, nonD = 0.0002, nonF = 0.0;
    public static double fullP = 0.007, fullI = 0.007, fullD = 0.0002, fullF = 0;

    public static double bigTolorance = 5, lilTolorance = 5;

    public static double slotZero = -95; //77;
    public static double slotOne = -218; //202;
    public static double slotTwo = -330; //316;
    public static double yuriSlotZero = 0; //10;
    public static double yuriSlotOne = -125; //
    public static double yuriSlotTwo = -250; // 226
    public static double slotZeroINone = -220;
    public static double slotOneINone = -330;
    public static double slotTwoINone = -95;
    public static double transferPosZero = -85 ,transferPosOne = -208 , transferPosTwo = -320;
    public static double drumStartTransferPos = 0;
    public static double transferSpeed = 0.7;
    public static double transferTransferSpeed = 1;
    public static double turnsPer360 = 3413.33;

    public static double transferPos = -340;
    public static double restPos = 0.9;
    public static double ballyDebug = - 1;

//    public static double transferSpeed = 0;
//    public static double intakeTransferSpeed = 0;

    public static double greenMinimum = 300;
    public static double purpleMinimum = 250;

    public static boolean stupid = true;

    public static double lazorThreshold = 5;
    public static int waitForSensor = 250;
    public static double autoSpeed = 0.6;

    public static double shooterError = 35;
    public static double accurateSHooterError = 5;
    public static double intakeTolarence = 35;
}
