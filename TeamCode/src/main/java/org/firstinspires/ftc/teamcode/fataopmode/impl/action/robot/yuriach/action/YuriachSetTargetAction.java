package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.action;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;

import java.util.function.Supplier;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;

public class YuriachSetTargetAction extends SequentialActionListRunner {
    YuriachSetTargetAction(Supplier<Double> target) {
        super(
                simply(() -> yuriach().setTarget(target))
        );
    }
}
