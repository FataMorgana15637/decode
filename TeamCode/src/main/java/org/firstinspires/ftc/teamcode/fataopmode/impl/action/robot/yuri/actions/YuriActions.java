package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions;

import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.HoodPos;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;

public class YuriActions {

    public static Action setVelocity(double power) {
        return new YuriSetVelocityAction(power);
    }

    public static Action restAction() {
        return new YuriStopAction();
    }

    public static Action setHood(HoodPos hoodPos) {
        return new YuriChangeHoodAction(hoodPos);
    }
}
