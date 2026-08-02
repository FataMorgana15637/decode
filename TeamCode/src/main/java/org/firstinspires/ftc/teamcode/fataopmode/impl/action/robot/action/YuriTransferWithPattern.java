package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.BallyColour;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.*;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;

public class YuriTransferWithPattern extends SequentialActionListRunner {

    YuriTransferWithPattern(boolean[] robotColor) {
        super(
                IntakeActions.constansSpeed()
                        .also(simply(() -> bally().findPattern(robotColor)))
                        .also(lazy(() -> BallyActions.setTarget(bally().order[0] == 0 ?
                                BallyConstants.transferPosZero : bally().order[0] == 1 ?
                                BallyConstants.transferPosOne : BallyConstants.transferPosTwo)))
//                        .then(delay(1))
//                        .then(IntakeActions.constansSpeed())
                        .waitUntil(() -> bally().isAlmostInPosition(10) && yuri().isInVelocity())
                        .then(BallyActions.setTransfer(BallyConstants.transferTransferSpeed)).after(500)
                        .then(delay(50))
                        .then(lazy(() ->Actions.helper(bally().order[0] == 0 ?
                                BallyColour.ZERO : bally().order[0] == 1 ?
                                BallyColour.ONE : BallyColour.TWO)))
//                        .waitUntil(() -> yuri().isInVelocity())//yuri().getTarget()*0.1))
//                        .then(delay(60))
//                        .then(delay(250))
                        .then(lazy(() -> Actions.helper(bally().order[1] == 0 ?
                                BallyColour.ZERO : bally().order[1] == 1 ?
                                BallyColour.ONE : BallyColour.TWO)))
//                        .waitUntil(() -> yuri().isInVelocity())//yuri().getTarget()*0.1))
//                        .then(delay(60))
//                        .then(delay(250))
                        .then(lazy(() -> Actions.helper(bally().order[2] == 0 ?
                                BallyColour.ZERO : bally().order[2] == 1 ?
                                BallyColour.ONE : BallyColour.TWO)))
                        .then(BallyActions.empty())
//                        .then(delay(250))
                        .then(BallyActions.setTransfer(0))
        );
    }
}
