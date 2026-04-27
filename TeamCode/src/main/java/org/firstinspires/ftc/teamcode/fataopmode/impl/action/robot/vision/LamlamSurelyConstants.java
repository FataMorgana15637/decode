package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision;

import com.bylazar.configurables.annotations.Configurable;
import org.firstinspires.ftc.teamcode.fataopmode.api.util.extrapolation.ExtrapolationMap;
@Configurable
public class LamlamSurelyConstants {
    public static double scale = 715.7794;
    public static double servoTestPos = 0.0;

    private static final ExtrapolationMap lamlamExtrapolation = new ExtrapolationMap()
            .put(17.4, 0.38)
            .put(15.66, 0.42)
            .put(7.63, 0.47)
            .put(0.55, 0.5)
            .put(1.29, 0.52)
            .put(-4.38, 0.56)
            .put(-9.2, 0.59)
            .put(-13.72, 0.62)
            .put(-16.54, 0.64);

    public static double getServoAngle(double angleVal) {
        return lamlamExtrapolation.exterpolate(angleVal);
    }
}
