package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.actions;

import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;

public class LamlamActions extends SequentialActionListRunner {
    public static Action ChangePipeline(int pipeline){
        return new LamlamChangePipelineAction(pipeline);
    }
}
