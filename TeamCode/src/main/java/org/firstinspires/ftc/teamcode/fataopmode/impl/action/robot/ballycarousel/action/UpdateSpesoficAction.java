package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action;

import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.LED.action.BlinkyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.BallyColour;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.BallySlots;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.repeatUntil;

public class UpdateSpesoficAction extends SequentialActionListRunner {
    UpdateSpesoficAction(BallySlots ballySlot) {
        super(
                repeatUntil(() -> !ballySlot.isEmpty(),
                        ballySlot.sensorUpdate())
                        .then(BlinkyActions.setColour(RevBlinkinLedDriver.BlinkinPattern.BLUE))
        );
    }
}
