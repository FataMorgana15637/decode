package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision;

import com.pedropathing.ftc.FTCCoordinates;
import com.pedropathing.geometry.PedroCoordinates;
import com.pedropathing.geometry.Pose;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.OpModeType;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.Subsystem;

import java.util.Arrays;
import java.util.function.Supplier;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.LamlamConstents.left;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;

public class Lamlam implements Subsystem {
    private static final Lamlam lamlam = new Lamlam();

    private boolean isEnabled = true;

    private int allianceColorPipeline = 6;
    private boolean isValid = false;
    private boolean see = false;

    private Pose3D shooterPos;
    private Pose pShooterPose;
    private Pose botPose;
    private double[] telemetryPoseInch = new double[] {0, 0,0};

    private double yuriachError = 0;

    private double obiliskValue = 0;
    private boolean[] arrayForTamar = new boolean[] {true, true, true};

    private int pipeStatus = 6;


    private Lamlam() {}
    public static Lamlam lamlam() {return lamlam; }
    private Limelight3A lamlamCam;
    Supplier<LLResult> result;

    @Override
    public void hardwareInit() {
        if (!isEnabled()) return;

        lamlamCam = FataMain.getCurrentOpMode().hardwareMap.get(Limelight3A.class, "lamlam");
        if (lamlamCam.getStatus().getPipelineIndex() != allianceColorPipeline){
            lamlamCam.pipelineSwitch(allianceColorPipeline);
        }
        lamlamCam.setPollRateHz(50);

        lamlamCam.start();
    }


    @Override
    public void opModeInit() {
        if (FataMain.getAllianceColor() == AllianceColor.BLUE){
            allianceColorPipeline = 6;
        } else if (FataMain.getAllianceColor() == AllianceColor.RED) {
            allianceColorPipeline = 5;
        }

        if (FataMain.getCurrentOpMode().getType() == OpModeType.TELEOP){
            lamlamCam.pipelineSwitch(allianceColorPipeline);
        }
    }

    @Override
    public void update() {
//        lamlamCam.updateRobotOrientation(yuriach().getCurrentHeading()+90);
        LLResult llResult = lamlamCam.getLatestResult();
        isValid = llResult != null && llResult.isValid();
            yuriachUpdate(llResult).schedule();
            obiliskUpdate(llResult).schedule();
//            botPoseUpdate(llResult).schedule();
//            telemetryUpdate().schedule();
    }

    @Override
    public void stop() {
    }

    @Override
    public boolean isEnabled() {
        return isEnabled;
    }


    public Action telemetryUpdate(){
        return simply(() -> {
            FataMain.getTelemetry().addData("see", see);
            FataMain.getTelemetry().addData("isValid", isValid);

            FataMain.getTelemetry().addData("shooterPose", shooterPos);
            FataMain.getTelemetry().addData("shoote pose inches", Arrays.toString(telemetryPoseInch));
            FataMain.getTelemetry().addData("pShooterPose", pShooterPose);
            FataMain.getTelemetry().addData("botPose", botPose);
            FataMain.getTelemetry().addData("tx", getYuriachError());

            FataMain.getTelemetry().addData("currentPipeLine", pipeStatus);
        });
    }


    private Action yuriachUpdate(LLResult llResult){
        return simply(() -> {
            if (isValid) {
                see = true;
                yuriachError = llResult.getTx();
            } else see = false;
        });
    }

    private Action obiliskUpdate(LLResult llResult){
        return simply(() -> {
            pipeStatus = lamlamCam.getStatus().getPipelineIndex();
            if (isValid && pipeStatus == 0) {
                obiliskValue = getPattern(llResult);
                arrayForTamar = getFieldArrayForLamam(obiliskValue);
            }
        });
    }

    private Action botPoseUpdate(LLResult llResult){
        return simply(() -> {
            shooterPos = llResult.getBotpose_MT2();
            pShooterPose = getShooterPoseAsPedro(shooterPos);
            botPose = shooterToBotPose(pShooterPose);
            telemetryPoseInch = new double[] {
                    shooterPos.getPosition().toUnit(DistanceUnit.INCH).x,
                    shooterPos.getPosition().toUnit(DistanceUnit.INCH).y,
                    shooterPos.getOrientation().getYaw(AngleUnit.DEGREES)
            };
        });
    }

    public boolean see(){
        return isValid;
    }


    public double getYuriachError(){
        if (isValid) return -yuriachError;
        return 0;
    }

    private Pose getShooterPoseAsPedro(Pose3D shooterPose){
        if (isValid) return new Pose(shooterPose.getPosition().toUnit(DistanceUnit.INCH).x, shooterPose.getPosition().toUnit(DistanceUnit.INCH).y, shooterPose.getOrientation().getYaw(),
                FTCCoordinates.INSTANCE).getAsCoordinateSystem(PedroCoordinates.INSTANCE);
        else return null;
    }

    private Pose shooterToBotPose(Pose shooterPose){
        if (shooterPose != null) {
            double theta = yuriach().getDeg();
            double x = shooterPose.getX() + left * Math.sin(theta);
            double y = shooterPose.getY() - left * Math.cos(theta);

            return new Pose(x, y, drive().getHeading());
        }else return null;
    }

    public Pose getBotPose() {
        if (isValid) return botPose;
        else return null;
    }

    private double getPattern(LLResult llResult){
        return llResult.getFiducialResults().get(0).getFiducialId();
    }

    private boolean[] getFieldArrayForLamam(double fiducialResult){
            if (fiducialResult == 21) return new boolean[] {true, false, false};
            if (fiducialResult == 22) return new boolean[] {false, true, false};
            if (fiducialResult == 23) return new boolean[] {false, false, true};
            return new boolean[] {false, false, false};
    }

    public void changePipeline(int pipeline){
        lamlamCam.pipelineSwitch(pipeline);
    }

    public boolean pipelineChanged(int pipeline){
        return lamlamCam.getStatus().getPipelineIndex() == pipeline;
    }

    public boolean[] getFieldArray(){
        return arrayForTamar;
    }
    public int getAllianceColorPipeline(){
        return allianceColorPipeline;
    }

    public int getPip(){
        return lamlamCam.getStatus().getPipelineIndex();
    }

    private Pose pedroToField(){
        Pose pose = new Pose(drive().getX(), drive().getY(), drive().getHeading(), PedroCoordinates.INSTANCE).getAsCoordinateSystem(FTCCoordinates.INSTANCE);
        return pose;
    }


}
