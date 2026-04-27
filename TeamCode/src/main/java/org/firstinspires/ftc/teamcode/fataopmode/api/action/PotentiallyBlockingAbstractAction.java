package org.firstinspires.ftc.teamcode.fataopmode.api.action;

public abstract class PotentiallyBlockingAbstractAction extends AbstractAction {
    protected boolean blocking;

    protected PotentiallyBlockingAbstractAction(boolean blocking) {
        this.blocking = blocking;
    }

    public Action asBlocking() {
        blocking = true;

        return this;
    }

    public Action asNonBlocking() {
        blocking = false;

        return this;
    }
}
