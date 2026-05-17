package org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple;


import org.firstinspires.ftc.teamcode.fataopmode.api.action.AbstractAction;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;

public class RepeatedAction extends AbstractAction {
    private final Action action;
    private final int times;
    private int count = 0;
    private boolean finished = false;

    public RepeatedAction(Action action, int times) {
        this.action = action;
        this.times = times;
    }

    @Override
    public void start() {
        super.start();

        count = 0;
        finished = false;

        action.start();
    }

    @Override
    public void run() {
        if (action.isFinished()) {
            action.end(false);

            count++;

            if (!(finished = count >= times)) action.start();
        }

        if (!finished) action.run();
    }

    @Override
    public void end(boolean interrupted) {
        action.end(interrupted && !finished);

        super.end(interrupted);
    }

    @Override
    public boolean isFinished() {
        return finished;
    }
}
