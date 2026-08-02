package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel;

import com.arcrobotics.ftclib.controller.PIDFController;
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.*;
import com.roboctopi.cuttlefishftcbridge.devices.CuttleDigital;
import com.roboctopi.cuttlefishftcbridge.devices.CuttleRevHub;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.Subsystem;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.BallyColour;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.BallySlots;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.CarouselMode;

import java.util.Arrays;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants.*;

@Configurable
public class BallyCarouselSubsystem implements Subsystem {
    private static final BallyCarouselSubsystem ballyCarouselSubsystem = new BallyCarouselSubsystem();
    private boolean isEnabled = true;

    public static BallyCarouselSubsystem bally() {
        return ballyCarouselSubsystem;
    }

    private CRServo servoOne;
    private CRServo servoTwo;

    private CuttleDigital lazorDigital;
    private CuttleDigital lazorDigitalTwo;

    private NormalizedColorSensor colorSensor;
    private NormalizedColorSensor secondery;
    private NormalizedColorSensor thirdery;

    private DcMotorEx transfer;

    private boolean isManuale = false;
    private double overridePower = 0;
    private double target = 0;

    private double transferSpeed = 0.0;

    private double currentDegrees = 0; //in maalot

    public BallyColour currentInInkate;
    public BallyColour currentInOne;
    private CarouselMode currentMode = CarouselMode.INTAKE;

    private final PIDFController nonPID = new PIDFController(nonP, nonI, nonD, nonF);
    private final PIDFController fullPID = new PIDFController(fullP, fullI, fullD, fullF);

    private boolean isBig = true;

    private boolean lazor_output = false;
    private int realGreen = 0;
    private boolean[] fildPattern = new boolean[] {true,false,false};
    public int[] order = new int[] {2, 1, 0};
    public boolean[] onRobot = new boolean[] {false, false, false};
    private double error;
    private double errorMinos;
    private double errorPlus;
    private double realTarget;
    private double gh;
    private double min;
    private double bnfklbnslb;

    private double lastUpdate = 0.0;
//    private int revs = 0;

    private BallyCarouselSubsystem() {}
    @Override

    public boolean isEnabled() {
        return isEnabled;
    }

    @Override
    public void hardwareInit() {
        servoOne = getCRServo("drumOne"); //the one we use
        servoTwo = getCRServo("drumTwo");
        transfer = getDcMotorEx("drumTransfer");

        transfer.setDirection(DcMotorSimple.Direction.FORWARD);
//        transfer.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        transfer.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

          lazorDigital = FataMain.getRobot().getControlHub().getDigital(0);
          lazorDigitalTwo = FataMain.getRobot().getControlHub().getDigital(4);

        colorSensor = getSnesor("colorSensor", false);
        BallySlots.ZERO.setSensor(colorSensor);
        secondery = getSnesor("secondery", false);
        BallySlots.ONE.setSensor(secondery);
        thirdery = getSnesor("thirdery", false);
        BallySlots.TWO.setSensor(thirdery);

        colorSensor.setGain(60);
        secondery.setGain(60);
        thirdery.setGain(60);

        FataMain.getRobot().getExpansionHub().setI2CBusSpeed(CuttleRevHub.I2CSpeed.HIGH_SPEED, 0);
        FataMain.getRobot().getExpansionHub().setI2CBusSpeed(CuttleRevHub.I2CSpeed.HIGH_SPEED, 1);
        FataMain.getRobot().getExpansionHub().setI2CBusSpeed(CuttleRevHub.I2CSpeed.HIGH_SPEED, 2);

        BallyColour.ZERO.placeForYuri = yuriSlotZero;
        BallyColour.ONE.placeForYuri = yuriSlotOne;
        BallyColour.TWO.placeForYuri = yuriSlotTwo;

        BallyColour.ZERO.placeForIntake = slotZero;
        BallyColour.ONE.placeForIntake = slotOne;
        BallyColour.TWO.placeForIntake = slotTwo;

        BallyColour.ZERO.placeForColor = slotZeroINone;
        BallyColour.ONE.placeForColor = slotOneINone;
        BallyColour.TWO.placeForColor = slotTwoINone;
    }

    @Override
    public void opModeInit() {
        if (!isEnabled()) return;
        setTarget(0.0);
        FataMain.getTelemetry().addData("drum pos", getCurrentTurn());
        FataMain.getTelemetry().addData("drum deg" , drumToDegrees(getCurrentTurn()));
        FataMain.getTelemetry().update();
        transferSpeed = 0;
    }

    @Override
    public void update() {
        if (!isEnabled()) return;
        currentDegrees = drumToDegrees(getCurrentTurn());
        lazor_output = !lazorDigitalTwo.getState() ||  !lazorDigital.getState();
        isBig = Math.abs(target - currentDegrees) % 360 >= 100;
        if (currentMode == CarouselMode.INTAKE) {
            currntCellUpdate().schedule();
            if (isAlmostInPosition(intakeTolarence)) {
                if (isSeeing() && currentInInkate != null) {
                    currentInInkate.setBeam();
                }
                snesorRun();
            }

        }


//        BallySlots.ZERO.sensorUpdate().schedule();
//        BallySlots.ONE.sensorUpdate().schedule();
//        BallySlots.TWO.sensorUpdate().schedule();
        pidUpdate().schedule();
        transferUpdate().schedule();
        telemntryUpdate().schedule();
        FataMain.getTelemetry().addData("is in positon", bally().isInPosition());
    }

    @Override
    public void stop() {
        if (!isEnabled()) return;
    }

    private Action pidUpdate() {
        return simply(() -> {
            if (!isManuale) {
                nonPID.setP(nonP);
                nonPID.setI(nonI);
                nonPID.setD(nonD);
                nonPID.setF(nonF);
                nonPID.setTolerance(bigTolorance);
                nonPID.setSetPoint(returnClosest(target));

                fullPID.setP(fullP);
                fullPID.setI(fullI);
                fullPID.setD(fullD);
                fullPID.setF(fullF);
                fullPID.setTolerance(lilTolorance);
                fullPID.setSetPoint(returnClosest(target));

                double nonUpdate = nonPID.calculate(currentDegrees);
                nonUpdate = Math.abs(nonPID.getPositionError()) > bigTolorance ?
                        nonUpdate : 0.0;

                double fullUpdate = fullPID.calculate(currentDegrees);
                fullUpdate = Math.abs(fullPID.getPositionError()) > lilTolorance ?
                        fullUpdate : 0.0;

                int ballCount = ballCount();
                boolean isEmpty = ballCount <= 1;
                servoOne.setPower(isEmpty? nonUpdate : fullUpdate);//isBig ? nonUpdate : fullUpdate);
                servoTwo.setPower(isEmpty? nonUpdate : fullUpdate);//isBig ? nonUpdate : fullUpdate);
                FataMain.getTelemetry().addData("drum BigUpdate", nonUpdate);
                FataMain.getTelemetry().addData("drum fullUpdate", fullUpdate);
                FataMain.getTelemetry().addData("isEmpty", isEmpty);
            }
            else {
                servoOne.setPower(overridePower);
                servoTwo.setPower(overridePower);
            }
        });
    }

    private Action currntCellUpdate() {
        return simply(() -> {
            bnfklbnslb = (currentDegrees % 360 >= 0 ? (currentDegrees % 360 - 360) : currentDegrees % 360);
            currentInInkate =
                    (bnfklbnslb >= BallyColour.ZERO.placeForIntake -20 &&
                            bnfklbnslb <= BallyColour.ZERO.placeForIntake + 20) ? BallyColour.ZERO :
                            ((bnfklbnslb >= BallyColour.ONE.placeForIntake - 20 &&
                                    bnfklbnslb <= BallyColour.ONE.placeForIntake + 20) ? BallyColour.ONE :
                                    (bnfklbnslb >= BallyColour.TWO.placeForIntake - 20 &&
                                            bnfklbnslb <= BallyColour.TWO.placeForIntake + 20) ? BallyColour.TWO :
                                            null);
            currentInOne =
                    (bnfklbnslb >= BallyColour.ZERO.placeForColor -20 &&
                            bnfklbnslb <= BallyColour.ZERO.placeForColor + 20) ? BallyColour.ZERO :
                            ((bnfklbnslb >= BallyColour.ONE.placeForColor - 20 &&
                                    bnfklbnslb <= BallyColour.ONE.placeForColor + 20) ? BallyColour.ONE :
                                    (bnfklbnslb >= BallyColour.TWO.placeForColor - 20 &&
                                            bnfklbnslb <= BallyColour.TWO.placeForColor + 20) ? BallyColour.TWO :
                                            null);
        });
    }

    private Action transferUpdate() {
        return simply(() ->
                transfer.setPower(transferSpeed)
        );
    }

    private Action telemntryUpdate() {
        return simply(() -> {
            FataMain.getTelemetry().addData("isForward", transfer.getVelocity() > 0);

            FataMain.getTelemetry().addData("beam One", !lazorDigitalTwo.getState());
            FataMain.getTelemetry().addData("beam two", !lazorDigital.getState());
//            FataMain.getTelemetry().addData("realGreen", realGreen);
//            FataMain.getTelemetry().addData("drumTurns", getCurrentTurn());
            FataMain.getTelemetry().addData("drumDegrees", currentDegrees);
            FataMain.getTelemetry().addData("fild", Arrays.toString(fildPattern));
            FataMain.getTelemetry().addData("order", Arrays.toString(order));
//            FataMain.getTelemetry().addData("onRobot", Arrays.toString(onRobot));
            FataMain.getTelemetry().addData("see", isSeeing());
//            FataMain.getTelemetry().addData("drumCurrentINIntake", currentInInkate);
//            FataMain.getTelemetry().addData("drumCurrentINOne", currentInOne);
//            FataMain.getTelemetry().addData("drumINOneColor", currentInOne != null ? currentInOne.getColor() : null);
//            FataMain.getTelemetry().addData("drumIsFull", currentSlot == null ? "null" : currentSlot.isFull());
//            FataMain.getTelemetry().addData("drumCurrent mode", currentMode);
//            FataMain.getTelemetry().addData("drumIsManuale", isManuale);
//            FataMain.getTelemetry().addData("drumi6InPotion", isInPosition());
//            FataMain.getTelemetry().addData("drumIsAlmostInPosition", isAlmostInPosition(intakeTolarence));
//            FataMain.getTelemetry().addData("drumGetEmptyCell", getEmptyCell());
//            FataMain.getTelemetry().addData("nextEmpty", getEmptyCell());
//
            FataMain.getTelemetry().addData("slot 0 color", BallySlots.ZERO.isPurple() ?
                    "purple" : (BallySlots.ZERO.isGreen() ? "green" : "empty"));
//
            FataMain.getTelemetry().addData("slot 1 color", BallySlots.ONE.isPurple() ?
                    "purple" : (BallySlots.ONE.isGreen() ? "green" : "empty"));

            FataMain.getTelemetry().addData("slot 2 color", BallySlots.TWO.isPurple() ?
                    "purple" : (BallySlots.TWO.isGreen() ? "green" : "empty"));
//            FataMain.getTelemetry().addData("tru slot zero", BallySlots.ZERO.isPurple());

//
//            FataMain.getTelemetry().addData("r", BallySlots.ZERO.sensorRed());
//            FataMain.getTelemetry().addData("b", BallySlots.ZERO.sensorBlue());
//            FataMain.getTelemetry().addData("g", BallySlots.ZERO.sensorGreen());
            FataMain.getTelemetry().addData("slot0 fuul", BallyColour.ZERO.isFull());
            FataMain.getTelemetry().addData("slot1 full", BallyColour.ONE.isFull());
            FataMain.getTelemetry().addData("slot2 full", BallyColour.TWO.isFull());
            FataMain.getTelemetry().addData("drumCurrent target", target);
            FataMain.getTelemetry().addData("drum real target", realTarget);
            FataMain.getTelemetry().addData("closest", returnClosest(target));
//            FataMain.getTe
//            lemetry().addData("drum error", error);
//            FataMain.getTelemetry().addData("drum error plus", errorPlus);
//            FataMain.getTelemetry().addData("drum error minos", errorMinos);
//            FataMain.getTelemetry().addData("drum min", min);
//            FataMain.getTelemetry().addData("drum gh", gh);
//            if (currentSlot != null) {FataMain.getTelemetry().addData("is full", currentSlot.isFull());}
    //        FataMain.getTelemetry().addData("transfer power",transferSpeed);
//            FataMain.getTelemetry().addData("bimBrake" , lazor_output);
//            FataMain.getTelemetry().addData("drumCurrentDegNormal", currentDegrees % 360);
        });
    }

    public void setTarget(double target) {
        this.target = target;
        isManuale = false;
    }

    public void setTransfer(double motorTarget) {
        this.transferSpeed = motorTarget;
    }

    public double getTransferSpeed(){
        return transfer.getVelocity();
    }

    public void setPower(double power) {
        this.overridePower = power;
        isManuale = true;
    }

    public double getEmptyCell() {
        for (BallyColour slot : BallyColour.values()) {
            if (slot.isEmpty()) return slot.placeForIntake;
        }
        return -1;
    }

    public void snesorRun(){
        if (currentInOne != null) {
            for (BallySlots slots : BallySlots.values()) {
                if (slots.green) currentInOne.setGreen();
                if (slots.purple) currentInOne.setPurple();
            }
            int nire = 0;
            if (currentInOne == BallyColour.ZERO) nire = 0;
            else if (currentInOne == BallyColour.ONE) nire = 1;
            else nire = 2;

            onRobot[nire] = currentInOne.getColor();
        }
    }
    public void updateAll(){
        BallySlots.ZERO.sensorUpdate().schedule();
        BallySlots.ONE.sensorUpdate().schedule();
        BallySlots.TWO.sensorUpdate().schedule();

    }

    public BallyColour getCurrentCell(){
        return currentInInkate;
    }

    public boolean isInPosition() {
        return Math.abs(nonPID.getPositionError()) <= bigTolorance;
    }

    public double drumToDegrees(double turns) {
        return (turns/turnsPer360)*360;
    }

    public void resetEncoder() {
        transfer.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        transfer.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }


    public double getCurrentDegrees() {
        return currentDegrees;
    }

    public double getCurrentTurn() {
        return -transfer.getCurrentPosition();
    }

    public void setCarouselMode(CarouselMode carouselMode) {
        this.currentMode = carouselMode;
    }

    public boolean isSeeing() {
        return lazor_output;
    }

    public void setLazor_output(boolean lazor_output) {
        this.lazor_output = lazor_output;
    }

    public boolean isAlmostInPosition(double by) {
        return Math.abs(nonPID.getPositionError()) <= by;
    }

//    0 = purple, 1 = green
    public int[] findPattern(boolean[] robotColors) {
        realGreen = findTheGreen(robotColors);
        if (fildPattern[0]) {
            order = new int[] {realGreen, (realGreen + 2) % 3, (realGreen + 1) % 3};
        } else {
            if (fildPattern[1]) {
                order = new int[] {(realGreen + 1) % 3, realGreen, (realGreen + 2) % 3};
            }
            else {
                order = new int[] {(realGreen + 2) % 3, (realGreen + 1) % 3, realGreen};
            }
        }
        return order;
    }

    public int findTheGreen(boolean[] robotColor) {
        int answer = 0;
        int i = 2;
        while(i >= 0) {
            if (robotColor[i]) answer = i;
            i = i - 1;
        }
        return answer;
    }

    public boolean isFull() {
        return BallyColour.ZERO.isFull() && BallyColour.ONE.isFull() && BallyColour.TWO.isFull();
    }

    public boolean[] getFildPattern() {
        return fildPattern;
    }

    public void setFildPattern(boolean[] fildPattern) {
        this.fildPattern = fildPattern;
    }

    public double returnClosest(double target) {
        realTarget = target + currentDegrees - (currentDegrees % 360);
        error = Math.abs(currentDegrees - realTarget);
        errorMinos = Math.abs(currentDegrees - realTarget - 360);
        errorPlus = Math.abs(currentDegrees - realTarget + 360);

        gh = Math.min(errorPlus, errorMinos);

        min = Math.min(gh, error);

        if (min == errorMinos) {

            return realTarget + 360;
        }

        else if (min == errorPlus) {
            return realTarget - 360;
        }

        else {
            return realTarget;
        }
    }

    public boolean[] getOnRobot() {
        return onRobot;
    }

    private int ballCount(){
        int ballCount = 0;
        for(BallyColour colour : BallyColour.values()){
            if (colour.isFull()) ballCount ++;
        }
        return ballCount;
    }

    public void emptyAll(){
        onRobot = new boolean[] {false, false, false};
        for (int i = 0; i <= 2; i++) {
            BallyColour.values()[i].empty();
            BallySlots.values()[i].empty();
        }
    }
}
