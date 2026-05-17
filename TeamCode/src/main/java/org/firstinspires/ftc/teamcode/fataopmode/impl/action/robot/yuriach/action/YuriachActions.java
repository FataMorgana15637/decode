package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.action;

import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;

import java.util.function.Supplier;

public class YuriachActions {
    public static Action setTarget(Supplier<Double> target) {
        return new YuriachSetTargetAction(target);
    }
}
