package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.autoAction;

import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.CarouselMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.delay;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.repeatUntil;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;

public class AutoIntakeTransfetAction extends SequentialActionListRunner {
    AutoIntakeTransfetAction() {
        super(
                IntakeActions.inhale()
                        .then(BallyActions.setMode(CarouselMode.INTAKE))
                        .then(BallyActions.setTarget(BallyConstants.slotZero))
                        .also(BallyActions.setTransfer(-0.3))
                        .waitUntil(() -> bally().isAlmostInPosition(20))
                        .then(
                                repeatUntil(() -> bally().getEmptyCell() == -1,
                                        IntakeActions.inhale()
                                                .waitUntil(() -> bally().isSeeing())
                                                .then(delay(100))
                                                .then(BallyActions.emptyCell())
//                                .then(delay(10))
                                ).then(
                                        delay(BallyConstants.waitForSensor)
                                                .then(repeatUntil(() -> bally().isSeeing(), Action.empty()))
                                )).stopWhen(() -> IntakeConstants.intakeActionStop)
                        .then(
//                                IntakeActions.chew()
                                        BallyActions.setTransfer(0)
                                        .also(YuriActions.setVelocity(YuriConstants.constantVelocity))
                        )
        );
    }
}
