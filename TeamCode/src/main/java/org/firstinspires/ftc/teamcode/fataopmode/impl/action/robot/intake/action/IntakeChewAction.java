package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeSubsystem.intake;

public class IntakeChewAction extends SequentialActionListRunner {
    IntakeChewAction() {
        super(
                simply(() -> intake().chew())
        );
    }
}
