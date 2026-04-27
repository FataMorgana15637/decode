package org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple;


import org.firstinspires.ftc.teamcode.fataopmode.api.action.AbstractAction;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;

public class SynchronizedAction extends AbstractAction {
    private final Action action;

    public SynchronizedAction(Action action) {
        this.action = action;
    }

    @Override
    public synchronized void start() {
        super.start();

        action.start();
    }

    @Override
    public synchronized void run() {
        action.run();
    }

    @Override
    public synchronized void end(boolean interrupted) {
        action.end(interrupted);

        super.end(interrupted);
    }

    @Override
    public synchronized boolean isFinished() {
        return action.isFinished();
    }
}
