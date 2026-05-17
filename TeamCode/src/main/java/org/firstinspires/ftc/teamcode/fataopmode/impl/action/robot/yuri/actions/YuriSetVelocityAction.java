package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;


public class YuriSetVelocityAction extends SequentialActionListRunner {
    YuriSetVelocityAction(double velocity) {
        super(
                simply(() -> yuri().setVelocityTarget(velocity))
        );
    }
}
