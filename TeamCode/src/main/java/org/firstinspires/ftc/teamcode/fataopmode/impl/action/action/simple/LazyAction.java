package org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple;


import org.firstinspires.ftc.teamcode.fataopmode.api.action.AbstractAction;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;

import java.util.function.Supplier;

public class LazyAction extends AbstractAction {
    private final Supplier<Action> action;
    private Action lazyAction;

    public LazyAction(Supplier<Action> action) {
        this.action = action;
    }

    @Override
    public void start() {
        (lazyAction = action.get()).start();

        super.start();
    }

    @Override
    public void run() {
        lazyAction.run();
    }

    @Override
    public void end(boolean interrupted) {
        lazyAction.end(interrupted);

        super.end(interrupted);
    }

    @Override
    public boolean isFinished() {
        return lazyAction != null && lazyAction.isFinished();
    }
}
