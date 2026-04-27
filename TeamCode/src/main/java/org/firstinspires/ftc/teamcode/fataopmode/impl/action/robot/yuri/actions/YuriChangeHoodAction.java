package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.HoodPos;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;

public class YuriChangeHoodAction extends SequentialActionListRunner {
    YuriChangeHoodAction(HoodPos pos) {
        super(
                simply(() -> yuri().setHoodPos(pos))
        );
    }
}
