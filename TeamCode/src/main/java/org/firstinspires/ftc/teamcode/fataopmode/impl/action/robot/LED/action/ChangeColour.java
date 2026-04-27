package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.LED.action;

import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.LED.BlinlklinLEDDriver.blinky;

public class ChangeColour extends SequentialActionListRunner {
    ChangeColour(RevBlinkinLedDriver.BlinkinPattern colour){
        super(simply(() -> blinky().setColour(colour)));
    }
}
