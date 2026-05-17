package org.firstinspires.ftc.teamcode.fataopmode.api.action;

import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.ParallelActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.ParallelActionRaceRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple.InterruptibleActionHandler;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple.RepeatedAction;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple.WaitAction;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple.WaitUntilAction;

import java.util.function.Supplier;

public interface Action {
    void start();

    void run();

    void end(boolean interrupted);

    boolean isStarted();

    boolean isFinished();

    default Action then(Action action1) {
        return new SequentialActionListRunner(this, action1);
    }

    default ParallelActionListRunner also(Action action1) {
        return new ParallelActionListRunner(this, action1);
    }

    default Action raceAgainst(Action action1) {
        return new ParallelActionRaceRunner(this, action1);
    }

    default Action whenInterrupted(Action action1) {
        return new InterruptibleActionHandler(this, action1);
    }

    default Action timeout(long ms) {
        return this.raceAgainst(new WaitAction(ms));
    }

    default Action stopWhen(Supplier<Boolean> condition) {
        return this.raceAgainst(new WaitUntilAction(condition));
    }

    default Action after(long ms) {
        return new WaitAction(ms).then(this);
    }

    default Action after(Supplier<Boolean> condition) {
        return new WaitUntilAction(condition).then(this);
    }

    default Action repeat(int times) {
        return new RepeatedAction(this, times);
    }

    default Action waitUntil(Supplier<Boolean> condition) {
        return this.then(new WaitUntilAction(condition));
    }

    default void schedule() {
        FataMain.getActionScheduler().schedule(this);
    }

    default void interrupt() {
        FataMain.getActionScheduler().interrupt(this);
    }

    static Action empty() {
        return ActionFactory.simply(() -> {});
    }
}
