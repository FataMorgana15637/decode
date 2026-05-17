package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.HoodPos;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;

public class StopppppAction extends SequentialActionListRunner {
    StopppppAction() {
        super(
                simply(() -> IntakeConstants.intakeActionStop = true)
                        .also(IntakeActions.chew())
                        .also(BallyActions.setTarget(BallyConstants.slotTwo))
                        .also(BallyActions.setTransfer(0))
                        .also(YuriActions.setVelocity(YuriConstants.stopVelocity))
                        .also(YuriActions.setHood(HoodPos.CLOSED))
        );
    }
}
