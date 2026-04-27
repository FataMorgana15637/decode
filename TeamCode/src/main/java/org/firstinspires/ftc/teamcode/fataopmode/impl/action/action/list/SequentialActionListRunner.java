package org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list;


import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.ActionListRunner;

public class SequentialActionListRunner extends ActionListRunner {
    private int index = -1;
    private Action currentAction = null;
    private boolean finished = false;

    public SequentialActionListRunner(Action... actions) {
        super(actions, true);
    }

    @Override
    public void start() {
        super.start();

        index = -1;
        finished = false;
    }

    @Override
    public void run() {
        if (currentAction == null || currentAction.isFinished()) {
            if (currentAction != null) currentAction.end(false);

            if (index++ >= actions.length - 1) {
                finished = true;

                return;
            }

            (currentAction = actions[index]).start();
        }

        currentAction.run();
    }

    @Override
    public void end(boolean interrupted) {
        if (currentAction != null) currentAction.end(
                interrupted || !currentAction.isFinished());

        super.end(interrupted);
    }

    @Override
    public boolean isFinished() {
        return !blocking || finished;
    }
}
