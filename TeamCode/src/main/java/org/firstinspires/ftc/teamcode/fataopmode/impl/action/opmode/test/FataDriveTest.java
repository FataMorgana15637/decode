package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveTerainSubsystem.drive;

//import static org.firstinspires.ftc.teamcode.pedroPathing.Tuning.*;
//import com.pedropathing.follower.*;

@Autonomous
public class FataDriveTest extends FataOpMode {
    public static double DISTANCE = 40;
    private boolean forward = true;

    private PathChain forwards;
    private PathChain backwards;

    @Override
    protected void onInit() {
        super.onInit();
        drive().setPose(new Pose(72,72,0));
        FataMain.setAllianceColor(AllianceColor.RED);
    }

    @Override
    protected void onGoGoGo() {
        super.onGoGoGo();
        forwards = drive().getAutoFoll().pathBuilder().addPath(
                new BezierLine(new Pose(72, 72), new Pose(DISTANCE + 72, 72))
        ).setConstantHeadingInterpolation(0).build();
        backwards = drive().getAutoFoll().pathBuilder().addPath(
                new BezierLine(new Pose(DISTANCE + 72, 72), new Pose(72, 72)))
                .setConstantHeadingInterpolation(0).build();
        drive().follow(forwards);
    }

    @Override
    protected void onPlayLoop() {
        super.onPlayLoop();

        if (!drive().getAutoFoll().isBusy()) {
            if (forward && gamepad1.cross) {
                forward = false;
                drive().follow(backwards);
            } else if (!forward && gamepad1.triangle) {
                forward = true;
                drive().follow(forwards);
            }
        }

        telemetry.update();
    }
}