package org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple;


import org.firstinspires.ftc.teamcode.fataopmode.api.action.AbstractAction;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;

public class InterruptibleActionHandler extends AbstractAction {
    private final Action action, interruptionResponse;

    public InterruptibleActionHandler(Action action, Action interruptionResponse) {
        this.action = action;
        this.interruptionResponse = interruptionResponse;
    }

    @Override
    public void start() {
        super.start();

        action.start();
    }

    @Override
    public void run() {
        action.run();
    }

    @Override
    public void end(boolean interrupted) {
        action.end(interrupted);

        if (interrupted) interruptionResponse.schedule();

        super.end(interrupted);
    }

    @Override
    public boolean isFinished() {
        return action.isFinished();
    }
}
