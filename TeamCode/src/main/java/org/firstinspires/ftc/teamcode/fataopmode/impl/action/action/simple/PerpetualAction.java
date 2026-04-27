package org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple;


import org.firstinspires.ftc.teamcode.fataopmode.api.action.AbstractAction;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;

public class PerpetualAction extends AbstractAction {
    private final Action action;
    private boolean wasFinished = true;

    public PerpetualAction(Action action) {
        this.action = action;
    }

    @Override
    public void run() {
        if (!action.isFinished()) {
            if (wasFinished) action.start();

            action.run();
        }

        if (action.isFinished() && !wasFinished)
            action.end(false);

        wasFinished = action.isFinished();
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
