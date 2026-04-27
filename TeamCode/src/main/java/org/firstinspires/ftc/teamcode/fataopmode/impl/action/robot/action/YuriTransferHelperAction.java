package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action;

import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.BallyColour;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.observe;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;
public class YuriTransferHelperAction extends SequentialActionListRunner {
    YuriTransferHelperAction(BallyColour ballyColour) {
        super(
//                observe(() -> yuri().getTarget() != 0,
                        BallyActions.setTarget(ballyColour.placeForYuri)
                                .waitUntil(() -> bally().isAlmostInPosition(BallyConstants.shooterError)
//                        () -> Action.empty()
//                        .then(delay(75))
        ));
    }
}
