package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

//import static org.firstinspires.ftc.teamcode.pedroPathing.Tuning.*;
import com.pedropathing.follower.*;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;

@TeleOp
public class followerTest extends FataOpMode {
    public static double DISTANCE = 40;
    private boolean forward = true;

    private Path forwards;
    private Path backwards;

    @Override
    protected void onInit() {
        super.onInit();
        drive().setPose(new Pose(72, 72, 0));
        FataMain.setAllianceColor(AllianceColor.RED);
    }

    @Override
    protected void onGoGoGo() {
        super.onGoGoGo();
        forwards = new Path(new BezierLine(new Pose(72, 72), new Pose(DISTANCE + 72, 72)));
        forwards.setConstantHeadingInterpolation(0);
        backwards = new Path(new BezierLine(new Pose(DISTANCE + 72, 72), new Pose(72, 72)));
        backwards.setConstantHeadingInterpolation(0);
    }

    @Override
    protected void onPlayLoop() {
        super.onPlayLoop();

        if (!drive().isFollowing()) {
            if (forward && gamepad1.cross) {
                forward = false;
                drive().follow(backwards);
            } else if (!forward && gamepad1.triangle) {
                forward = true;
                drive().follow(forwards);
            }
        }

    }
}