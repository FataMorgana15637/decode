package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.Subsystem;

import java.util.function.Supplier;

@Configurable
public class LamlamSurely implements Subsystem {
    private static final LamlamSurely lamlam = new LamlamSurely();

    private boolean isEnabled = false;

    private Servo lamlamServo;
    public boolean see;
    private double yawDeg;
    private double pitchDeg;
    private double ballDeg;
    private double ballDist;
    private double tagVal;
    private double distance;
    private double lamlamErrorForYuriach;
    private double currentPipLine = 0;
    private double allianceColorPipeline = 5;
    private Pose3D yuriachPos;
    private double yuriachDist;
    private double servoPos = 0.5;


    private LamlamSurely() {}

    public static LamlamSurely lamlamSurely(){
        return lamlam;
    }

    private Limelight3A lamlamCam;
    Supplier<LLResult> result;

    @Override
    public void hardwareInit() {
        if(!isEnabled()) return;


        if (FataMain.getAllianceColor() == AllianceColor.BLUE){
            allianceColorPipeline = 6;
        } else if (FataMain.getAllianceColor() == AllianceColor.RED) {
            allianceColorPipeline = 5;
        }

        lamlamServo = getServo("lamlam");

        lamlamCam = FataMain.getCurrentOpMode().hardwareMap.get(Limelight3A.class, "limelight");
        if (lamlamCam.getStatus().getPipelineIndex() != allianceColorPipeline){
            lamlamCam.pipelineSwitch((int) allianceColorPipeline);
        }

        lamlamCam.setPollRateHz(50);

        lamlamCam.start();
    }

    @Override
    public void opModeInit() {

    }

    @Override
    public void update() {
        LLResult llResult = lamlamCam.getLatestResult();
        lamlamCam.reloadPipeline();
        if (llResult != null && llResult.isValid()) {
            see = true;
            currentPipLine = llResult.getPipelineIndex();
            if (currentPipLine == allianceColorPipeline) {
                yawDeg = llResult.getTx();
                see = llResult.getFiducialResults().get(0).getFiducialId() == 20
                        || llResult.getFiducialResults().get(0).getFiducialId() == 24;
                servoPos = LamlamSurelyConstants.getServoAngle(pitchDeg);
//                FataMain.getTelemetry().addData("distPos", llResult.getTa());
//                FataMain.getTelemetry().addData("tx", yawDeg);
//                FataMain.getTelemetry().addData("distance", distance);
                pitchDeg = -llResult.getTy();
                yuriachPos = llResult.getBotpose();
                distance = - llResult.getFiducialResults().get(0).getCameraPoseTargetSpace().getPosition().z;
//                FataMain.getTelemetry().addData("yuriachDist", distance);
//                FataMain.getTelemetry().addData("yuriach Kinda Pos", yuriachPos.toString());


            } else if (currentPipLine == 0) {
                double[] pythonOutputs = llResult.getPythonOutput();
                if (pythonOutputs != null && pythonOutputs.length > 0) {
                    ballDeg = pythonOutputs[0];
                    ballDist = pythonOutputs[1];
             }
            } else if (currentPipLine == 7) {
                tagVal = llResult.getFiducialResults().get(0).getFiducialId();;
//            }


            } else {
                see = false;
            }

//            FataMain.getTelemetry().addData("see", see);
        }
        else see = false;
    }

    @Override
    public void stop() {
        lamlamCam.stop();

    }

    @Override
    public boolean isEnabled() {
        return isEnabled;
    }

    public void switchPip(int pip) {
        lamlamCam.pipelineSwitch(pip);
    }
    public boolean isValid(){
        return see;
    }
    public double getYaw(){
        return yawDeg;
    }


    public double getPitch(){
        return pitchDeg;
    }
    public double getDist(){
        return distance;
    }
    public double getBallYaw(){
        return ballDeg;
    }
    public double getBallDist(){
        return ballDist;
    }
    public double getTagVal(){
        return tagVal;
    }
    public double getLamlamErrorForYuriach() {
        if (see && currentPipLine == allianceColorPipeline){
            lamlamErrorForYuriach = yawDeg;
        }
        else lamlamErrorForYuriach = 0;
        return lamlamErrorForYuriach;
    }
    public double getCurrentPip() {
        return currentPipLine;
    }

}
