package org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple;


import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;

public class SimpleAction implements Action {
    private final Runnable action;
    private boolean finished = false;

    public SimpleAction(Runnable action) {
        this.action = action;
    }

    @Override
    public void start() {
        finished = false;
    }

    @Override
    public void run() {
        action.run();

        finished = true;
    }

    @Override
    public void end(boolean interrupted) {
        finished = false;
    }

    @Override
    public boolean isFinished() {
        return finished;
    }

    @Override
    public boolean isStarted() {
        return !finished;
    }
}
