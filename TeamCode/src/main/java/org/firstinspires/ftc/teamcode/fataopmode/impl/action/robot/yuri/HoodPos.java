package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri;


import java.util.function.Supplier;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;


public enum HoodPos {
    CLOSED(() -> YuriConstants.hoodClosed),
    NEAR(() -> YuriConstants.AhoodNear),
    FAR(() -> YuriConstants.AhoodFar),
    SEE(() -> YuriConstants.hoodSee),
    AUTO(() -> YuriConstants.hoodAuto),
    TEST(() -> YuriConstants.BhoodTest),
    CALC(() -> yuri().getCalcHood());


    public Supplier<Double> pos;
    HoodPos(Supplier<Double> pos) {
        this.pos = pos;
    }
}