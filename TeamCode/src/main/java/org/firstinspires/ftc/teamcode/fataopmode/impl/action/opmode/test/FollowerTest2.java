package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

//import static org.firstinspires.ftc.teamcode.pedroPathing.Tuning.*;
import com.pedropathing.follower.*;

@TeleOp
public class FollowerTest2 extends LinearOpMode {
    public static double DISTANCE = 40;
    private boolean forward = true;
    private Follower follower;

    private Path forwards;
    private Path backwards;

    @Override
    public void runOpMode() throws InterruptedException {
        follower = Constants.createAutoFollower(hardwareMap);
        follower.setStartingPose(new Pose(72, 72));

        waitForStart();
        follower.activateAllPIDFs();
        forwards = new Path(new BezierLine(new Pose(72, 72), new Pose(DISTANCE + 72,72)));
        forwards.setConstantHeadingInterpolation(0);
        backwards = new Path(new BezierLine(new Pose(DISTANCE + 72,72), new Pose(72, 72)));
        backwards.setConstantHeadingInterpolation(0);
        follower.followPath(forwards);
        while (!isStopRequested()) {
            long currnt = System.currentTimeMillis();
            follower.update();

            if (!follower.isBusy()) {
                if (forward && gamepad1.cross) {
                    forward = false;
                    follower.followPath(backwards);
                } else if (!forward && gamepad1.triangle) {
                    forward = true;
                    follower.followPath(forwards);
                }
            }

            telemetry.addData("loopTime", System.currentTimeMillis() - currnt);
            telemetry.update();
        }
    }
}