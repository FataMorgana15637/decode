package org.firstinspires.ftc.teamcode.fataopmode.api.opmode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
//import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.Lamlam.lamlam;

public class FataOpMode extends LinearOpMode {
    private final OpModeType type;
    private OpModeStage stage;
    private boolean endOpMode = false;

    protected FataOpMode() {
        this.type = OpModeType.getTypeFor(this);
    }

    @Override
    public void runOpMode() {
        stage = OpModeStage.INIT;
        FataMain.onOpModeInit(this);
        onInit();

        while (!isStarted() && !isStopRequested()) {
            stage = OpModeStage.INIT_LOOP;
            FataMain.onOpModeInitLoop();
            onInitLoop();
            FataMain.getTelemetry().update();
        }

        waitForStart();

        if (!isStopRequested()) {
            stage = OpModeStage.GOGOGO;
           FataMain.onOpModePlay();
            onGoGoGo();
        }

        while (opModeIsActive() && !isStopRequested() && !endOpMode) {
            long ga = System.currentTimeMillis();
            stage = OpModeStage.PLAY_LOOP;
            FataMain.onOpModePlayLoop();
            telemetry.addData("loop time" , System.currentTimeMillis() - ga);
            onPlayLoop();
            FataMain.getTelemetry().update();
        }

        stage = OpModeStage.STOP;
        onStop();
        FataMain.onOpModeStop();
    }

    protected void onInit() {}

    protected void onInitLoop() {}

    protected void onGoGoGo() {}

    protected void onPlayLoop() {
        FataMain.poseHistory = drive().getPoseHistory();
    }

    protected void onStop() {}

    public OpModeType getType() {
        return type;
    }

    public OpModeStage getStage() {
        return stage;
    }

    public void endOpMode() {
        endOpMode = true;
    }

}
