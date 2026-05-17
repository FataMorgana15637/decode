package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.actions;

import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.Lamlam.lamlam;

public class LamlamChangePipelineAction extends SequentialActionListRunner {
    LamlamChangePipelineAction(int pipeline){
        super(
                simply(() -> lamlam().changePipeline(pipeline))
        );
    }
}
