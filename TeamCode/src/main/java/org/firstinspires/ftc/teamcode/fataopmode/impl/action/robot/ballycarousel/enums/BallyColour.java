package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums;


public enum BallyColour {
    ZERO,
    ONE,
    TWO;

    private boolean purple = false, green = false;
    private boolean beam = false;
    public double placeForIntake;
    public double placeForYuri;
    public double placeForColor;

    public boolean isFull() {
        return beam;
    }

    public void empty() {
        purple = green = beam = false;
    }

    public void full(){
        beam = purple = green = true;
    }

    public void setGreen() {
        purple = false;
        green = true;
    }

    public void setPurple() {
        purple = true;
        green = false;
    }

    public void setBeam() {
        beam = true;
    }

    public boolean isBeam() {
        return beam;
    }

    public boolean isEmpty() {
        return !isFull() && !green && !purple;
    }

    public boolean getColor() {
        return green;
    }

    public boolean isGreen() {
        return green;
    }

    public boolean isPurple() {
        return purple;
    }
}

//