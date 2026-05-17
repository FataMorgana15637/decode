package org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple;


import org.firstinspires.ftc.teamcode.fataopmode.api.action.AbstractAction;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;

import java.util.function.Supplier;

public class RepeatUntilAction extends AbstractAction {
    private final Action action;
    private final Supplier<Boolean> condition;
    private boolean finished = false;

    public RepeatUntilAction(Action action, Supplier<Boolean> condition) {
        this.action = action;
        this.condition = condition;
    }

    @Override
    public void start() {
        super.start();

        finished = false;

        action.start();
    }

    @Override
    public void run() {
        if (action.isFinished()) {
            action.end(false);

            finished = condition.get();

            if (!finished) action.start();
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
