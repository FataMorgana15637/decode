package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.delay;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeSubsystem.intake;

public class IntakeSpitForTimeAction extends SequentialActionListRunner {
    IntakeSpitForTimeAction(int time) {
        super(
                simply(() -> intake().spit()),
                delay(time),
                simply(() -> intake().chew())
        );
    }
}
