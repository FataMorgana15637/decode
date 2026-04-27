package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;

public class YuriStopAction extends SequentialActionListRunner {
    YuriStopAction() {
        super(
                simply(() -> {
                    yuri().setVelocityTarget(0.0);
                })
        );
    }
}
