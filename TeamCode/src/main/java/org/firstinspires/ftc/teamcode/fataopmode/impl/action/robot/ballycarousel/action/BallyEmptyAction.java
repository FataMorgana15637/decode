package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;

public class BallyEmptyAction extends SequentialActionListRunner {
    BallyEmptyAction() {
        super(
                simply(() -> bally().emptyAll())
        );
    }
}
