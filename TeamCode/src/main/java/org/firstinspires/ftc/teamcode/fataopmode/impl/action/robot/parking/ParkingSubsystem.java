package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.parking;//package org.firstinspires.ftc.teamcode.fataopmode.impl.robot.parking;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.Subsystem;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;

//@Configurable
public class ParkingSubsystem extends Subsystem {
    private static boolean isEnabled = true;
    private static final ParkingSubsystem parkingSubsystem = new ParkingSubsystem();

    private ParkingSubsystem() {}

    public static ParkingSubsystem parking() {
        return parkingSubsystem;
    }

    private Servo parkR;
    private Servo parkL;

    private ParkingPos parkingPos = ParkingPos.START_POS;

    @Override
    public void hardwareInit() {
        parkR = getServo("parkR");
        parkL = getServo("parkL");

        parkL.setDirection(Servo.Direction.REVERSE);
    }

    @Override
    public void opModeInit() {
        setParkingPos(ParkingPos.START_POS);
    }

    @Override
    public void update() {
        parkingUpdate().schedule();
    }

    @Override
    public void stop() {}

    @Override
    public boolean isEnabled() {
        return isEnabled;
    }

    public ParkingPos getParkingPos() {
        return parkingPos;
    }

    public void setParkingPos(ParkingPos parkingPos) {
        this.parkingPos = parkingPos;
    }

    private Action parkingUpdate() {
        return simply(() -> {
            parkR.setPosition(ParkingConstants.debug  == -1 ? parkingPos.pos.get() : ParkingConstants.debug);
            parkL.setPosition(ParkingConstants.debug == -1 ? parkingPos.pos.get() : ParkingConstants.debug);
        });
    }
}
