package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action;


import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;

public class IntakeActions {
    public static Action inhale() { return new IntakeInhaleAction(); }

    public static Action chew() { return new IntakeChewAction(); }

    public static Action spit() { return new IntakeSpitAction(); }

    public static Action inhale(int time) { return new IntakeInhaleForTimeAction(time); }

    public static Action spit(int time) { return new IntakeSpitForTimeAction(time); }

    public static Action constansSpeed() { return new IntakeConstantSpeedAction(); }

    private IntakeActions() {
        throw new UnsupportedOperationException();
    }
}
