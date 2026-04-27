package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.parking;

import java.util.function.Supplier;

public enum ParkingPos {
    PARKING(() -> ParkingConstants.parking),
    START_POS(() -> ParkingConstants.parkingStartPos);

    public Supplier<Double> pos;
    ParkingPos(Supplier<Double> pos) { this.pos = pos;}
}
