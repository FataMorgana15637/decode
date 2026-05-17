package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.LED.action;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.observe;

public class BallyColorAction extends SequentialActionListRunner {
    BallyColorAction(boolean color) {
        super(
                observe(() -> color,() -> BlinkyActions.green(), () -> BlinkyActions.purple())
        );
    }
}
