package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.autoAction;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.Actions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.CarouselMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.HoodPos;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;

public class AutoYuriTransferAction extends SequentialActionListRunner {
    AutoYuriTransferAction() {
        super(
                BallyActions.setMode(CarouselMode.SHOOT)
                        .then(simply(() -> IntakeConstants.intakeActionStop = true))
                        .then(YuriActions.setVelocity(YuriConstants.autoVelocity))
                        .then(YuriActions.setHood(HoodPos.AUTO))
                        .then(Actions.yuriTransferAction())
        );
    }

    AutoYuriTransferAction(boolean[] robotColor) {
        super(
                BallyActions.setMode(CarouselMode.SHOOT)
                        .then(simply(() -> IntakeConstants.intakeActionStop = true))
                        .then(YuriActions.setVelocity(yuri().getCalcVelocity()))
                        .then(YuriActions.setHood(HoodPos.CALC))
                        .then(Actions.yuriTransferAction(robotColor))
        );
    }
}
