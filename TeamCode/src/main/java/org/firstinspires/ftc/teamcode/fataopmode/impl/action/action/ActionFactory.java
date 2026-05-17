package org.firstinspires.ftc.teamcode.fataopmode.impl.action.action;

import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.ParallelActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.ParallelActionRaceRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple.*;

import java.util.function.Supplier;

public class ActionFactory {
    public static SimpleAction simply(Runnable action) {
        return new SimpleAction(action);
    }

    public static WaitAction delay(long ms) {
        return new WaitAction(ms);
    }

    public static WaitUntilAction await(Supplier<Boolean> condition) {
        return new WaitUntilAction(condition);
    }

    public static ObserverAction observe(Supplier<Boolean> condition, Supplier<Action> a, Supplier<Action> b) {
        return new ObserverAction(condition, a, b);
    }

    public static LazyAction lazy(Supplier<Action> action) {
        return new LazyAction(action);
    }

    public static SynchronizedAction asSynchronized(Action action) {
        return new SynchronizedAction(action);
    }

    public static RepeatedAction repeat(int times, Action action) {
        return new RepeatedAction(action, times);
    }

    public static RepeatUntilAction repeatUntil(Supplier<Boolean> condition, Action action) {
        return new RepeatUntilAction(action, condition);
    }

    public static PerpetualAction perpetually(Action action) {
        return new PerpetualAction(action);
    }

    public static SequentialActionListRunner sequentially(Action... actions) {
        return new SequentialActionListRunner(actions);
    }

    public static ParallelActionListRunner inParallel(Action... actions) {
        return new ParallelActionListRunner(actions);
    }

    public static ParallelActionRaceRunner asRace(Action... actions) {
        return new ParallelActionRaceRunner(actions);
    }

    private ActionFactory() {
        throw new UnsupportedOperationException();
    }
}
