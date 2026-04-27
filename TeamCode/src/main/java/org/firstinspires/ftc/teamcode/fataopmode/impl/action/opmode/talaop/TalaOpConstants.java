package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.talaop;


import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.geometry.Pose;

@Configurable
public class TalaOpConstants {
    public static float joystickBreakFollowingThreshold = 0.075f, slowModeThreshold = 0.075f;

    public static long forwardConst = 300, backwordsConst = 60;

    public static double ga = 90;
    public static double ga2 = 0;

    public static double chakingPos = -52;

    public static double pidPos1 = -94, pidPOs2 = -220, pidPos3 = -340, gagaga = 1;

    public static double almostPos = 20;

    public static Pose posiPosBlue = new Pose(112,30);
    public static Pose posiPosRed = new Pose(112,30).mirror();


    private TalaOpConstants() {
        throw new UnsupportedOperationException();
    }
}
