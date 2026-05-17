package org.firstinspires.ftc.teamcode.fataopmode.api.logging;

public enum SliceSource {
    ACTION(false);

    private final boolean enabled;

    SliceSource(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isEnabled() {
        return enabled;
    }
}
