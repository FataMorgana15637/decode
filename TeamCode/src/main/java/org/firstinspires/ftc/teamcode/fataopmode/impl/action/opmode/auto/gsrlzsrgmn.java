package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.auto;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;

//@Autonomous
public class gsrlzsrgmn extends FataOpMode {
    private Follower follower;

    @Override
    protected void onInit() {
        super.onInit();
        follower = Constants.createAutoFollower(FataMain.getCurrentOpMode().hardwareMap);
        follower.setPose(new Pose(30.9,135.4,Math.toRadians(-90)).mirror());
    }

    @Override
    protected void onGoGoGo() {
        super.onGoGoGo();
        follower.setPose(new Pose(30.9,135.4,Math.toRadians(-90)).mirror());

        simply(() -> follower.followPath(follower.pathBuilder()
                .addPath(new BezierLine(
                        new Pose(30.9, 135.4).mirror(),
                        new Pose(72 , 72).mirror()
                        )).setConstantHeadingInterpolation(Math.toRadians(-90))
                .build())).schedule();
    }

    @Override
    protected void onPlayLoop() {
        super.onPlayLoop();
        follower.update();
        FataMain.drawCurrent();
    }
}
