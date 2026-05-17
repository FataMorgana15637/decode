package org.firstinspires.ftc.teamcode.fataopmode.api.opmode;

public interface DriveVectorInputs {
    float x();

    float y();

    float rot();

    boolean slow();

    default float[] asArray() {
        return new float[] {
                y(), x(), rot()
        };
    }
}
