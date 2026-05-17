package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action;

import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.BallySlots;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.CarouselMode;

public class BallyActions {
    public static Action emptyCell() {
        return new BallyGoToEmptyAction();
    }

    public static Action setTarget(double target) {
        return new BallyMoveToSpecificAction(target);
    }

    public static Action setPower(double power) {
        return new BallyMoveSpeedAction(power);
    }
//
//    public static Action Transfer() {
//        return new BallyTransferAction();
//    }

    public static Action empty(){
        return new BallyEmptyAction();
    }

    public static Action setTransfer(double speed) {
        return new BallyTransferSpeedAction(speed);
    }

    public static Action setMode(CarouselMode carouselMode) { return new BallyChangeModeAction(carouselMode); }

    public static Action updateSepecific(BallySlots ballySlots) {
        return new UpdateSpesoficAction(ballySlots);
    }

    public static Action updateAllSensors() {
        return new UpdateSensorsAction();
    }
}

