package org.firstinspires.ftc.teamcode.fataopmode.api.logging;

import android.util.Log;

public class SliceImpl implements Slice {
    private final boolean enabled;
    private long startTime = -1;
    private long endTime = -1;

    private final SliceSource source;

    public SliceImpl(boolean enabled, SliceSource source) {
        this.source = source;
        this.enabled = enabled && source.isEnabled();
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public void start() {
        if (!enabled) return;

        this.startTime = System.currentTimeMillis();
    }

    @Override
    public void complete() {
        if (!enabled) return;

        this.endTime = System.currentTimeMillis();

        if (this.getSource().isEnabled())
            Log.i(this.getClass().getName(),
                "start time = " + this.getStartTime() +
                        ", runtime = " + this.getRunningTime() +
                        ", end time = " + this.getEndTime() +
                        ", completed = " + this.isCompleted());
    }

    @Override
    public long getStartTime() {
        return this.startTime;
    }

    @Override
    public long getEndTime() {
        return this.endTime;
    }

    @Override
    public SliceSource getSource() {
        return source;
    }
}
