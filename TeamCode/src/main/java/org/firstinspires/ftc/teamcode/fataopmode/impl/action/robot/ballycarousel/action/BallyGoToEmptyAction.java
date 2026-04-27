package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action;

import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.observe;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;

public class BallyGoToEmptyAction extends SequentialActionListRunner {

    BallyGoToEmptyAction() {
        super(
                observe(() -> bally().getEmptyCell() != -1,
                        () -> BallyActions.setTarget(bally().getEmptyCell()).waitUntil(() -> bally().isAlmostInPosition(BallyConstants.intakeTolarence)),
                        () -> Action.empty())
        );
    }
}
