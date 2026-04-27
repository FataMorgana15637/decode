package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.LED.action.BlinkyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.BallySlots;

public class UpdateSensorsAction extends SequentialActionListRunner {
    UpdateSensorsAction() {
        super(
                BallyActions.updateSepecific(BallySlots.ZERO)
                        .raceAgainst(BallyActions.updateSepecific(BallySlots.ONE))
                        .raceAgainst(BallyActions.updateSepecific(BallySlots.TWO))
                        .timeout(150)
                        .then(BlinkyActions.red())
        );
    }
}
