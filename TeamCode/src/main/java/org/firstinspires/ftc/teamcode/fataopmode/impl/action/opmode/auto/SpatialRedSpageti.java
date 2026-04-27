package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.auto;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.Actions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.autoAction.AutoActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;


import static org.firstinspires.ftc.teamcode.fataopmode.api.action.Action.empty;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.*;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.action.DriveActions.follow;
//import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.Lamlam.lamlam;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;

@Configurable
@Autonomous(name = "SpatialRedSpaghepti" , group = "auto")
public class SpatialRedSpageti extends FataOpMode {
    //   8.6 inc מהגב לאיסוף
//   30.9 מהקצה לצד
    private Paths paths;

    @Override
    protected void onInit() {
        bally().resetEncoder();
        yuriach().resetImu();
    }

    @Override
    protected void onGoGoGo() {
        FataMain.setAllianceColor(AllianceColor.RED);
//        lamlam().changePipeline(0);
        drive().setPose(new Pose(30.9,135.4,Math.toRadians(-90)).mirror());//(19, 121, Math.toRadians(143)));
        paths = new Paths(drive().secretAutoFunk());
        yuriach().resetImu();
        bally().resetEncoder();
        yuriach().lookForGoal = true;

        follow(paths.getPattern)
                .then(simply(() -> {
//                    lamlam().changePipeline(0);
                    yuriach().lookForGoal = false;
                }))
                .waitUntil(() -> !drive().isFollowing())
//                .then(await(() -> lamlam().see()).timeout(1000))
//                .then(lazy(() -> simply(() -> bally().setFildPattern(lamlam().getFieldArray()))))

                .then(follow(paths.firstShoot))
                .then(simply(() -> {
//                    lamlam().changePipeline(lamlam().getAllianceColorPipeline());
                    yuriach().lookForGoal = true;
                }))
                .then(IntakeActions.constansSpeed()
                        .then(YuriActions.setVelocity(YuriConstants.constantVelocity)))
                .waitUntil(() -> !drive().isFollowing())
                .then(lazy(() -> AutoActions.yuri(new  boolean[] {true, false, false})))//new boolean[] {false ,true ,false})))

                .then(simply(() -> IntakeConstants.intakeActionStop = false))
                .then(follow(paths.Intake1))
                .then(BallyActions.setTarget(BallyConstants.slotZero))
                .waitUntil(() -> bally().isAlmostInPosition(20))
                .then(YuriActions.setVelocity(0))
                .waitUntil(() -> !drive().isFollowing())
                .then(follow(paths.ga, 0.4))
                .then(AutoActions.intake().timeout(3700))

                .then(simply(() -> IntakeConstants.intakeActionStop = true))
                .then(follow(paths.secShoot))
                .then(YuriActions.setVelocity(YuriConstants.constantVelocity))
                .waitUntil(() -> !drive().isFollowing())
                .then(lazy(() -> AutoActions.yuri(new boolean[] {false,false, true})))//new boolean[] {false, false, true})))
                .schedule();
    }

    @Override
    protected void onPlayLoop() {
        super.onPlayLoop();
        FataMain.drawCurrent();
        FataMain.getTelemetry().addData("is besy", drive().isFollowing());
        FataMain.getTelemetry().addData("cordenetSystem", drive().getPose().getCoordinateSystem());
    }

    public static class Paths {
        public PathChain getPattern;
        public PathChain firstShoot;
        public PathChain Intake1;
        public PathChain ga;
        public PathChain secShoot;
        public PathChain intake2;
        public PathChain haha;
        public PathChain shoot3;

        public Pose startPose = new Pose(30.9, 135.4).mirror();
        public Pose obiliskPos = new Pose(45, 120).mirror();
        public Pose firtYuri = new Pose(52, 100).mirror();
        public Pose firtIntake = new Pose(43, 88).mirror();
        public Pose gaa = new Pose(16, 86).mirror();
        public Pose secYuri = new Pose(44.5,119).mirror();
        public Pose secIntake = new Pose(45, 62).mirror();
        public Pose secIntakeControlPos = new Pose(51, 60).mirror();
        public Pose hahaPos = new Pose(9, 62).mirror();
        public Pose thirdYuri = new Pose(55, 100).mirror();
        public Pose thirdYuriControlPos = new Pose(28, 62).mirror();

        public Paths(Follower follower) {
            getPattern = follower.pathBuilder().addPath(
                            new BezierLine(
                                    startPose,
                                    obiliskPos
                            )).setConstantHeadingInterpolation(Math.toRadians(-90))
                    .build();

            firstShoot = follower.pathBuilder().addPath(
                            new BezierLine(
                                    obiliskPos,
                                    firtYuri
                            )).setConstantHeadingInterpolation(Math.toRadians(-90))
                    .setTValueConstraint(0.7) // 0-1
                    .setHeadingConstraint(Math.toRadians(10)) //rad error
                    .setTranslationalConstraint(1) //error inch
                    .setTimeoutConstraint(50) //mlsec
                    .build();

            Intake1 = follower.pathBuilder().addPath(
                            new BezierLine(
                                    firtYuri,
                                    firtIntake
                            )).setLinearHeadingInterpolation(Math.toRadians(-90), Math.toRadians(0))
                    .build();

            ga = follower.pathBuilder().addPath(
                            new BezierLine(
                                    firtIntake,
                                    gaa
                            )).setConstantHeadingInterpolation(Math.toRadians(0))
                    .build();

            secShoot = follower.pathBuilder().addPath(
                            new BezierLine(
                                    gaa,
                                    secYuri
                            )).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(-90))
                    .setTValueConstraint(0.7) // 0-1
                    .setHeadingConstraint(Math.toRadians(10)) //rad error
                    .setTranslationalConstraint(1) //error inch
                    .setTimeoutConstraint(50) //mlsec
                    .build();

            intake2 = follower.pathBuilder().addPath(
                            new BezierCurve(
                                    secYuri,
                                    secIntakeControlPos,
                                    secIntake
                            )).setLinearHeadingInterpolation(Math.toRadians(-90) ,Math.toRadians(0))
                    .build();

            haha = follower.pathBuilder().addPath(
                            new BezierLine(
                                    secIntake,
                                    hahaPos
                            )).setConstantHeadingInterpolation(Math.toRadians(0))
                    .build();



            shoot3 = follower.pathBuilder().addPath(
                            new BezierCurve(
                                    hahaPos,
                                    thirdYuriControlPos,
                                    thirdYuri
                            )).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(-90))
                    .setTValueConstraint(0.7) // 0-1
                    .setHeadingConstraint(Math.toRadians(10)) //rad error
                    .setTranslationalConstraint(1) //error inch
                    .setTimeoutConstraint(50) //mlsec
                    .build();
        }
    }
}

