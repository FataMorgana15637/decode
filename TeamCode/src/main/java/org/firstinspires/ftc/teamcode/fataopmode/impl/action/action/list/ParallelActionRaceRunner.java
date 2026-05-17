package org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list;


import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.ActionListRunner;

public class ParallelActionRaceRunner extends ActionListRunner {
    public ParallelActionRaceRunner(Action... actions) {
        super(actions, true);
    }

    @Override
    public void start() {
        super.start();

        for (Action a : actions) a.start();
    }

    @Override
    public void run() {
        for (Action a : actions) a.run();
    }

    @Override
    public void end(boolean interrupted) {
        for (Action a : actions) a.end(
                interrupted || !a.isFinished());

        super.end(interrupted);
    }

    @Override
    public boolean isFinished() {
        if (!blocking) return true;

        for (Action a : actions) if (a.isFinished()) return true;

        return false;
    }
}
