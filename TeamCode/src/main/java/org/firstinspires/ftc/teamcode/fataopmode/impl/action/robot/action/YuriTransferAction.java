package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.LED.action.BlinkyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.BallyColour;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;

public class YuriTransferAction extends SequentialActionListRunner {
    YuriTransferAction() {
        super(
                BallyActions.setTarget(BallyConstants.slotTwo)
//                        .also(YuriActions.setVelocity(yuri().getCalcVelocity()))
                        .then(IntakeActions.constansSpeed())
                        .waitUntil(() -> bally().isAlmostInPosition(20) && yuri().isInVelocity())
                        .then(BallyActions.setTransfer(BallyConstants.transferTransferSpeed))
                        .waitUntil(() -> yuri().isInVelocity())
                        .then(Actions.helper(BallyColour.ZERO))
//                        .waitUntil(() -> yuri().isInVelocity())
//                        .then(delay(250))
                        .then(Actions.helper(BallyColour.ONE))
//                        .waitUntil(() -> yuri().isInVelocity())
//                        .then(delay(250))
                        .then(Actions.helper(BallyColour.TWO))
                        .then(BallyActions.empty())
//                        .then(delay(250))
                        .then(BlinkyActions.black())
                        .then(BallyActions.setTransfer(0))

        );
    }
}
