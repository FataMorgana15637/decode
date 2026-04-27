package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.LED.action;

import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;

public class BlinkyActions {
    public static Action red(){
        return new ChangeColour(RevBlinkinLedDriver.BlinkinPattern.RED);
    }

    public static Action blue(){
        return new ChangeColour(RevBlinkinLedDriver.BlinkinPattern.BLUE);
    }

    public static Action black(){
        return new ChangeColour(RevBlinkinLedDriver.BlinkinPattern.BLACK);
    }

    public static Action purple(){
        return new ChangeColour(RevBlinkinLedDriver.BlinkinPattern.VIOLET);
    }

    public static Action green() {
        return new ChangeColour(RevBlinkinLedDriver.BlinkinPattern.GREEN);
    }

    public static Action yellow() {
        return new ChangeColour(RevBlinkinLedDriver.BlinkinPattern.YELLOW);
    }

    public static Action ballColor(boolean color) {
        return new BallyColorAction(color);
    }

    public static Action setColour(RevBlinkinLedDriver.BlinkinPattern colour){
        return new ChangeColour(colour);
    }

}
