package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.CarouselMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;

public class IntakeTransferActionTry extends SequentialActionListRunner {
    IntakeTransferActionTry(){
        super(
                IntakeActions.inhale()
                        .also(BallyActions.setMode(CarouselMode.INTAKE))
                        .also(BallyActions.setTarget(BallyConstants.slotZero))
                        .also(BallyActions.setTransfer(-0.3))
                        .waitUntil(() -> bally().isSeeing())
                        .then(BallyActions.setTarget(BallyConstants.slotOne))
        );
    }
}
