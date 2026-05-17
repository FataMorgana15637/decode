package org.firstinspires.ftc.teamcode.fataopmode.api.action;


import org.firstinspires.ftc.teamcode.fataopmode.api.logging.Slice;
import org.firstinspires.ftc.teamcode.fataopmode.api.logging.SliceContainer;
import org.firstinspires.ftc.teamcode.fataopmode.api.logging.SliceImpl;
import org.firstinspires.ftc.teamcode.fataopmode.api.logging.SliceSource;

public abstract class AbstractAction implements Action, SliceContainer {
    private final Slice slice;
    private boolean started = false;

    protected AbstractAction() {
        this(false);
    }

    protected AbstractAction(boolean log) {
        this(log, SliceSource.ACTION);
    }

    protected AbstractAction(boolean log, SliceSource source) {
        slice = new SliceImpl(log, source);
    }

    @Override
    public Slice getSlice() {
        return slice;
    }

    @Override
    public void start() {
        slice.start();

        started = true;
    }

    @Override
    public boolean isStarted() {
        return started;
    }

    @Override
    public void end(boolean interrupted) {
        slice.complete();

        started = false;
    }
}
