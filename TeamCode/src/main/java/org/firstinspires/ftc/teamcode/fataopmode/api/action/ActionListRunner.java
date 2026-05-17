package org.firstinspires.ftc.teamcode.fataopmode.api.action;

public abstract class ActionListRunner extends PotentiallyBlockingAbstractAction {
    protected final Action[] actions;

    protected ActionListRunner(Action[] actions, boolean blocking) {
        super(blocking);

        this.actions = actions;
    }
}
