package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums;

import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;

public enum BallySlots {
    ZERO,
    ONE,
    TWO;

    private NormalizedColorSensor snesor;
    public boolean green = false;
    public boolean purple = false;
    private int colours;
    private int inputGreen;
    private int inputPurple;
//    CuttleDigital

    public void setSensor(NormalizedColorSensor sensor) {
        this.snesor = sensor;
    }


    public Action sensorUpdate() {
        return Action.empty();
//        return simply(() -> {
//            NormalizedRGBA color = snesor.getNormalizedColors();
//            if (color.red == 0) return;
//            if (color.blue > 0.08 && color.green / color.red > 1.8 && color.alpha < 0.85) {
//
//                green = true;
//                purple = false;
//            } else if (color.blue > 0.08 && color.green / color.red <= 1.8 && color.alpha < 0.85) {
//                green = false;
//                purple = true;
//            }
//            else green = purple = false;
//
//
//        });
    }

    public float sensorGreen() {
        return (snesor.getNormalizedColors().green);
    }
    public float sensorBlue() {
        return (snesor.getNormalizedColors().blue);
    }

    public boolean isGreen(){
        return green;
    }
    public boolean isPurple(){
        return purple;
    }
    public boolean isEmpty(){
        return !isGreen() && !isPurple();
    }

    public void empty() {
        purple = green = false;
    }
}
