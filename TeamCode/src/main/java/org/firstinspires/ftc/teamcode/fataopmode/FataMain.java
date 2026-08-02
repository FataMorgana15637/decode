package org.firstinspires.ftc.teamcode.fataopmode;

import com.bylazar.telemetry.PanelsTelemetry;
import com.pedropathing.geometry.Pose;
import com.pedropathing.util.PoseHistory;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.FataRobot;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.Drawing;
import org.firstinspires.ftc.teamcode.fataopmode.api.util.MultipleTelemetry;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionScheduler;

import java.util.List;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;


public class FataMain {
    private static FataOpMode currentOpMode = null;
    private static AllianceColor allianceColor = null;

    private static final FataRobot robot = new FataRobot();
    private static final ActionScheduler actionScheduler = new ActionScheduler();

    public static PoseHistory poseHistory;

    public static FataOpMode getCurrentOpMode() {
        return currentOpMode;
    }

    public static Telemetry getTelemetry() {
        return currentOpMode.telemetry;
    }

    public static Gamepad getGamepad1() {
        return currentOpMode.gamepad1;
    }

    public static Gamepad getGamepad2() {
        return currentOpMode.gamepad2;
    }

    public static AllianceColor getAllianceColor() {
        return allianceColor;
    }

    public static void setAllianceColor(AllianceColor allianceColor) {
        FataMain.allianceColor = allianceColor;
    }

    public static Pose getGoalPos() {
        return allianceColor.get();
    }

    public static FataRobot getRobot() {
        return robot;
    }

    public static ActionScheduler getActionScheduler() {
        return actionScheduler;
    }

    public static void onOpModeInit(FataOpMode opMode) {
        actionScheduler.clear();

        currentOpMode = opMode;
        currentOpMode.telemetry = new MultipleTelemetry(
                PanelsTelemetry.INSTANCE.getTelemetry().getWrapper(),
                currentOpMode.telemetry
        );

        robot.init();
    }

    public static void onOpModeInitLoop() {
        PanelsTelemetry.INSTANCE.getTelemetry().update(currentOpMode.telemetry);
    }

    public static void onOpModePlay() {

    }

    public static void onOpModePlayLoop() {
        actionScheduler.run();
        robot.update();
//       PanelsTelemetry.INSTANCE.getTelemetry().update(currentOpMode.telemetry);
    }

    public static void onOpModeStop() {
        actionScheduler.clear();

        robot.stop();

        currentOpMode = null;
    }

    public static void addData(String a, String b) {
        PanelsTelemetry.INSTANCE.getTelemetry().addData( a, b );
    }

    private FataMain(HardwareMap hardwareMap, boolean b) {}

    public static void drawCurrent() {
        try {
            Drawing.drawRobot(drive().getPose());
            Drawing.sendPacket();
        } catch (Exception e) {
            throw new RuntimeException("Drawing failed " + e);
        }
    }

    public static void drawCurrentAndHistory() {
        Drawing.drawPoseHistory(poseHistory);
        drawCurrent();
    }
}
