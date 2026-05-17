package org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple;


import org.firstinspires.ftc.teamcode.fataopmode.api.action.AbstractAction;

public class WaitAction extends AbstractAction {
    private final long ms;
    private long startTime = -1;

    public WaitAction(long ms) {
        this.ms = ms;
    }

    @Override
    public void start() {
        super.start();

        startTime = System.currentTimeMillis();
    }

    @Override
    public void run() {}

    @Override
    public boolean isFinished() {
        return System.currentTimeMillis() - startTime > ms;
    }
}
