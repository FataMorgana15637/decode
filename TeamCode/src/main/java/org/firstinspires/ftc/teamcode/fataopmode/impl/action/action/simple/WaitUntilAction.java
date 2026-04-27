package org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple;


import org.firstinspires.ftc.teamcode.fataopmode.api.action.AbstractAction;
import org.firstinspires.ftc.teamcode.fataopmode.api.logging.SliceSource;

import java.util.function.Supplier;

public class WaitUntilAction extends AbstractAction {
    private final Supplier<Boolean> condition;

    public WaitUntilAction(Supplier<Boolean> condition) {
        this(condition, false);
    }

    public WaitUntilAction(Supplier<Boolean> condition, boolean log) {
        this(condition, log, SliceSource.ACTION);
    }

    public WaitUntilAction(Supplier<Boolean> condition, boolean log, SliceSource source) {
        super(log, source);

        this.condition = condition;
    }

    @Override
    public void run() {}

    @Override
    public boolean isFinished() {
        return condition.get();
    }
}
