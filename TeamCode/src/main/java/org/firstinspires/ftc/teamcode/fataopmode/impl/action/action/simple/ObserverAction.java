package org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple;


import org.firstinspires.ftc.teamcode.fataopmode.api.action.AbstractAction;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;

import java.util.function.Supplier;

public class ObserverAction extends AbstractAction {
    private final Supplier<Boolean> condition;
    private final Supplier<Action> a, b;
    private Action action;

    public ObserverAction(Supplier<Boolean> condition, Supplier<Action> a, Supplier<Action> b) {
        this.condition = condition;
        this.a = a;
        this.b = b;
    }

    @Override
    public void start() {
        super.start();

        (action = (condition.get() ? a : b).get()).start();
    }

    @Override
    public void run() {
        action.run();
    }

    @Override
    public void end(boolean interrupted) {
        if (action != null) action.end(interrupted);

        super.end(interrupted);
    }

    @Override
    public boolean isFinished() {
        return action.isFinished();
    }
}
