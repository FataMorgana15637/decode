package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.Subsystem;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple.SimpleAction;

import java.util.function.Supplier;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;

@Configurable
public class IntakeSubsystem implements Subsystem {
    private static final IntakeSubsystem intakeSubsystem =  new IntakeSubsystem();

    private IntakeSubsystem() {}

    public static IntakeSubsystem intake() {
        return intakeSubsystem;
    }

    DcMotorEx inhaler;
    private Supplier<Double> power = () -> 0.0;
    boolean isEnable = true;
    public static double inhalPower = 1.0;

    @Override
    public void hardwareInit() {
        if (!isEnabled()) return;

        inhaler = getDcMotorEx("inhaler");
        inhaler.setDirection(DcMotorSimple.Direction.REVERSE );
    }

    @Override
    public void opModeInit() {
        if (!isEnabled()) return;
        this.power = () -> 0.0;
    }

    @Override
    public void update() {
        if (!isEnabled()) return;

        motorUpdate().schedule();
//        FataMain.getTelemetry().addData("intakeTarget", power.get());
    }

    @Override
    public void stop() {
        if (!isEnabled()) return;
    }

    @Override
    public boolean isEnabled() {
        return isEnable;
    }

    private SimpleAction motorUpdate() {
        return simply(() -> inhaler.setPower(power.get()));
    }

    public void setPower(Supplier<Double> power) {
        this.power = power;
    }

    public void inhale() {
        this.power = () -> inhalPower;
    }

    public void chew() {
        this.power = () -> 0.0;
    }

    public void spit() {
        this.power = () -> -1.0;
    }
}