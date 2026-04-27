package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action;

import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.LED.action.BallyColorAction;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.LED.action.BlinkyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.CarouselMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;

import static com.sun.tools.doclint.Entity.empty;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.*;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;

public class IntakeTransferRealAction extends SequentialActionListRunner {
    IntakeTransferRealAction() {
        super(
                IntakeActions.inhale()
                        .also(BallyActions.setMode(CarouselMode.INTAKE))
                        .then(BallyActions.setTarget(BallyConstants.slotZero))
                        .also(BallyActions.setTransfer(-0.3))
                        .waitUntil(() -> bally().isAlmostInPosition(BallyConstants.intakeTolarence))
                        .then(
                                repeatUntil(() -> bally().getEmptyCell() == -1,
                                        IntakeActions.inhale()

//                                                .then(BallyActions.updateAllSensors())
//                                                .then(observe(() -> bally().currentInOne != null,
//                                                        () -> BlinkyActions.ballColor(bally().currentInOne.getColor()),
//                                                        () -> Action.empty()))
                                                .waitUntil(() -> bally().isSeeing())
                                                .then(delay(25))
                                                .then(BallyActions.emptyCell())
                        ))
                        .stopWhen(() -> IntakeConstants.intakeActionStop)
                        .then(BallyActions.setTarget(BallyConstants.slotZero))
                        .waitUntil(() -> bally().isAlmostInPosition(20))
//                        .then(BallyActions.updateAllSensors())
                        .then(
                                BallyActions.setTransfer(0)
                                        .then(YuriActions.setVelocity(YuriConstants.constantVelocity))
                                        .then(BlinkyActions.setColour(RevBlinkinLedDriver.BlinkinPattern.BEATS_PER_MINUTE_PARTY_PALETTE))
                        )
        );
    }
}
