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
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.autoAction.AutoActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.actions.LamlamActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.*;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.await;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.action.DriveActions.follow;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.Lamlam.lamlam;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;

@Configurable
@Autonomous(name = "BlueSpagheptiILoveYagelMom" , group = "auto")
public class BlueSpaghepti extends FataOpMode {
//   8.6 inc מהגב לאיסוף
//   30.9 מהקצה לצד
    private Paths paths;

    @Override
    protected void onInit() {
        bally().resetEncoder();
        yuriach().resetImu();
        FataMain.setAllianceColor(AllianceColor.BLUE);
    }

    @Override
    protected void onInitLoop() {
        super.onInitLoop();
        while (lamlam().pipelineChanged(0) && !isStopRequested())
            lamlam().changePipeline(0);
    }

    @Override
    protected void onGoGoGo() {
        FataMain.setAllianceColor(AllianceColor.BLUE);
        drive().setPose(new Pose(30.9,135.4,Math.toRadians(-90)));//(19, 121, Math.toRadians(143)));
        paths = new Paths(drive().secretAutoFunk());
        yuriach().resetImu();
        bally().resetEncoder();
//        yuriach().lookForGoal = true;

        simply(() -> {
//            yuriach().lookForGoal = false;
            lamlam().changePipeline(0);
        })
                .then(follow(paths.getPattern))
                .waitUntil(() -> !drive().isFollowing())

                .then(delay(500))
                .then(await(() -> lamlam().see()).timeout(1000))
                .then(lazy(() -> simply(() -> bally().setFildPattern(lamlam().getFieldArray()))))
                .then(LamlamActions.ChangePipeline(6))

                .then(follow(paths.firstShoot))
                .then(IntakeActions.constansSpeed())
                .then(YuriActions.setVelocity(YuriConstants.constantVelocity))
                .waitUntil(() -> !drive().isFollowing())
                .then(lazy(() -> AutoActions.yuri(new  boolean[] {true, false, false}))) //new boolean[] {false ,true ,false})))

                .then(simply(() -> IntakeConstants.intakeActionStop = false))
                .then(follow(paths.Intake1))
                .then(BallyActions.setTarget(BallyConstants.slotZero))
                .waitUntil(() -> bally().isAlmostInPosition(20))
                .then(YuriActions.setVelocity(0))
                .waitUntil(() -> !drive().isFollowing())
                .then(follow(paths.ga, 0.4))
                .then(AutoActions.intake().timeout(3500))

                .then(simply(() -> IntakeConstants.intakeActionStop = true))
                .then(follow(paths.secShoot))
                .then(YuriActions.setVelocity(YuriConstants.constantVelocity))
                .waitUntil(() -> !drive().isFollowing())
                .then(lazy(() -> AutoActions.yuri(new boolean[] {false,false, true})))//new boolean[] {false, false, true})))

                .then(simply(() -> IntakeConstants.intakeActionStop = false))
                .then(follow(paths.intake2))
                .then(BallyActions.setTarget(BallyConstants.slotZero))
                .waitUntil(() -> !drive().isFollowing() && bally().isAlmostInPosition(20))
                .then(follow(paths.haha, 0.45))
                .then(AutoActions.intake().timeout(3500))

                .then(simply(() -> IntakeConstants.intakeActionStop = true))
                .then(follow(paths.shoot3))
                .then(YuriActions.setVelocity(YuriConstants.constantVelocity))
                .waitUntil(() -> !drive().isFollowing())
                .then(lazy(() -> AutoActions.yuri(new boolean[] {false, true, false})))// new boolean[] {false, true, false})))
                 .schedule();
    }

    @Override
    protected void onPlayLoop() {
        super.onPlayLoop();
        FataMain.drawCurrent();
        FataMain.getTelemetry().addData("is besy", drive().isFollowing());
        FataMain.getTelemetry().addData("alliance colour", FataMain.getAllianceColor());
        FataMain.getTelemetry().addData("cordenetSystem", drive().getPose().getCoordinateSystem());
        FataMain.getTelemetry().update();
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

        public Pose startPose = new Pose(30.9, 135.4);
        public Pose obiliskPos = new Pose(45, 120);
        public Pose firtYuri = new Pose(52, 100);
        public Pose firtIntake = new Pose(43, 84);
        public Pose gaa = new Pose(16, 84);
        public Pose secYuri = new Pose(52,78);
        public Pose secIntake = new Pose(45, 62);
        public Pose secIntakeControlPos = new Pose(51, 60);
        public Pose hahaPos = new Pose(9, 62);
        public Pose thirdYuri = new Pose(55, 100);
        public Pose thirdYuriControlPos = new Pose(28, 62);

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
                    )).setConstantHeadingInterpolation(Math.toRadians(-60))
                    .setTValueConstraint(0.7) // 0-1
                    .setHeadingConstraint(Math.toRadians(10)) //rad error
                    .setTranslationalConstraint(1) //error inch
                    .setTimeoutConstraint(50) //mlsec
                    .build();

            Intake1 = follower.pathBuilder().addPath(
                    new BezierLine(
                            firtYuri,
                            firtIntake
                    )).setLinearHeadingInterpolation(Math.toRadians(-60), Math.toRadians(180))
                    .build();

            ga = follower.pathBuilder().addPath(
                    new BezierLine(
                            firtIntake,
                            gaa
                    )).setConstantHeadingInterpolation(Math.toRadians(180))
                    .build();

            secShoot = follower.pathBuilder().addPath(
                    new BezierLine(
                            gaa,
                            secYuri
                    )).setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(-60))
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
                    )).setLinearHeadingInterpolation(Math.toRadians(-60) ,Math.toRadians(180))
                    .build();

            haha = follower.pathBuilder().addPath(
                    new BezierLine(
                            secIntake,
                            hahaPos
                    )).setConstantHeadingInterpolation(Math.toRadians(180))
                    .build();



            shoot3 = follower.pathBuilder().addPath(
                    new BezierCurve(
                            hahaPos,
                            thirdYuriControlPos,
                            thirdYuri
                    )).setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(-60))
                    .setTValueConstraint(0.7) // 0-1
                    .setHeadingConstraint(Math.toRadians(10)) //rad error
                    .setTranslationalConstraint(1) //error inch
                    .setTimeoutConstraint(50) //mlsec
                    .build();
    }
 }
}

