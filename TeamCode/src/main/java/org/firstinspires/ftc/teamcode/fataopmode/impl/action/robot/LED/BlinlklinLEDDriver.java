package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.LED;

import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.Subsystem;


public class BlinlklinLEDDriver implements Subsystem {
    private static final BlinlklinLEDDriver blinlklinLEDDriver = new BlinlklinLEDDriver();
    RevBlinkinLedDriver blinky;
    RevBlinkinLedDriver.BlinkinPattern pattern = RevBlinkinLedDriver.BlinkinPattern.BLACK;

    private boolean isEnabled = true;

    public static final BlinlklinLEDDriver blinky(){
        return blinlklinLEDDriver;
    }

    @Override
    public void hardwareInit() {
        blinky = FataMain.getCurrentOpMode().hardwareMap.get(RevBlinkinLedDriver.class, "blinky");
    }

    @Override
    public void opModeInit() {

    }

    @Override
    public void update() {
//        if (yuri().getGoalDist() > YuriConstants.farMaxDist || yuri().getGoalDist() < YuriConstants.nearMinDist) {
//            blinky.setPattern(RevBlinkinLedDriver.BlinkinPattern.RED);
//        }
//        else blinky.setPattern(pattern);
        blinky.setPattern(pattern);
    }

    @Override
    public void stop() {

    }

    @Override
    public boolean isEnabled() {
        return isEnabled;
    }

    public void setColour(RevBlinkinLedDriver.BlinkinPattern colour){
        pattern = colour;
    }

}
