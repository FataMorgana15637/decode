package org.firstinspires.ftc.teamcode.fataopmode.impl.action.action;


import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple.SimpleAction;

import java.util.ArrayList;
import java.util.List;

public class ActionScheduler {
    private final List<Action> actions = new ArrayList<>();

    public void schedule(Action a) {
        if (actions.contains(a)) throw new UnsupportedOperationException(
                "Trying to schedule an already scheduled action instance of type " + a.getClass().getName());

        actions.add(a);
    }

    public void interrupt(Action a) {
        if (!actions.contains(a)) return;

        if (a.isFinished() && !(a instanceof SimpleAction)) return;

        a.end(true);
        actions.remove(a);
    }

    public void run() {
        List<Action> temp = new ArrayList<>(actions);

//        Collections.copy(temp, actions);

        temp.forEach(a -> {
            if (!a.isStarted()) a.start();

            a.run();

            if (a.isFinished()) {
                a.end(false);
                actions.remove(a);
            }
        });
    }

    public void clear() {
//        actions.forEach(a -> a.end(true));

        actions.clear();
    }
}
