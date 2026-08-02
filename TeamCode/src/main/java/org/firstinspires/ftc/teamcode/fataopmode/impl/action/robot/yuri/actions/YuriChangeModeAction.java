package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriMode;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;

public class YuriChangeModeAction extends SequentialActionListRunner {
    YuriChangeModeAction(YuriMode mode){
        super(
                simply(() -> yuri().setMode(mode))
        );
    }
}
