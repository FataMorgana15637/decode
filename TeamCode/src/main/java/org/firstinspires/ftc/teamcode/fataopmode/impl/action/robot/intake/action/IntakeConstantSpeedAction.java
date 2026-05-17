package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeConstants;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeSubsystem.intake;

public class IntakeConstantSpeedAction extends SequentialActionListRunner {
    IntakeConstantSpeedAction() {
        super(
                simply(() ->
                        intake().setPower(() -> IntakeConstants.constensSpeed))
        );
    }
}
