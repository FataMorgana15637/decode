package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.lazy;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.action.DriveActions.follow;
//import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.Lamlam.lamlam;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;

import com.pedropathing.follower.Follower;
import com.pedropathing.paths.PathChain;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.YuriTransferWithPattern;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.autoAction.AutoActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.actions.LamlamActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriSetVelocityAction;

@Autonomous(name = "RedFarNine" , group = "auto")
public class RedFarNine extends FataOpMode {
    private Paths paths;
    @Override
    protected void onInit(){
        super.onInit();
        bally().resetEncoder();
        yuriach().resetImu();
    }

    @Override
    protected void onInitLoop(){
//        while (lamlam().pipelineChanged(0) && !isStopRequested())
//            lamlam().changePipeline(0);
    }

    @Override
    protected void onGoGoGo(){
        FataMain.setAllianceColor(AllianceColor.RED);
//        lamlam().changePipeline(0);
        drive().setPose(new Pose(88, 8 ,Math.toRadians(90)));
        paths = new Paths(drive().secretAutoFunk());
        yuriach().resetImu();
        bally().resetEncoder();
        yuriach().lookForGoal = false;

        YuriActions.setVelocity(yuri().getCalcVelocity())
//        .then(AutoActions.lamlamPattern())
               .then(simply(() -> yuriach().lookForGoal = true))
               .then(lazy(() -> AutoActions.yuri(new boolean[] {true, false, false})))

                .then(simply(() -> IntakeConstants.intakeActionStop = false))
                .then(follow(paths.intakeOne))
                .also(BallyActions.setTarget(BallyConstants.slotZero))
                .waitUntil(() -> !drive().isFollowing() && bally().isAlmostInPosition(20))
                .then(YuriActions.setVelocity(0))
                .waitUntil(() -> !drive().isFollowing())
                .then(follow(paths.intakeOneDrive, 0.4))
                .then(AutoActions.intake().timeout(3500))

                .then(simply(() -> IntakeConstants.intakeActionStop = true))
                .then(follow(paths.yuriOne))
                .also(YuriActions.setVelocity(YuriConstants.constantVelocity))
                .waitUntil(() -> !drive().isFollowing())
                .then(lazy(() -> AutoActions.yuri(new boolean[] {true, false, false})))

                .then(simply(() -> IntakeConstants.intakeActionStop = false))
                .then(follow(paths.curveToIntakeTwo))
                .also(BallyActions.setTarget(BallyConstants.slotZero))
                .waitUntil(() -> !drive().isFollowing() && bally().isAlmostInPosition(20))
                .then(follow(paths.intakeTwo, 0.4))
                .then(AutoActions.intake().timeout(3500))

                .then(simply(() -> IntakeConstants.intakeActionStop = true))
                .then(follow(paths.yuriTwo))
                .also(YuriActions.setVelocity(YuriConstants.constantVelocity))
                .waitUntil(() -> !drive().isFollowing())
                .then(AutoActions.yuri(new boolean[] {false, true, false}));


    }

    @Override
    protected void onPlayLoop(){
        super.onPlayLoop();

    }

    public static class Paths {
        public PathChain intakeOne;
        public PathChain intakeOneDrive;
        public PathChain yuriOne;
        public PathChain curveToIntakeTwo;
        public PathChain intakeTwo;
        public PathChain yuriTwo;
        public PathChain intakeThree;
        public PathChain intakeThreeDrive;
        public PathChain yuriThree;

        public Paths(Follower follower) {
            intakeOne = follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(88.000, 8.000),

                                    new Pose(102.000, 36.000)
                            )
                    ).setLinearHeadingInterpolation(Math.toRadians(90), Math.toRadians(0))

                    .build();

            intakeOneDrive = follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(102.000, 36.000),
                                    new Pose(135.000, 36.000)
                            )
                    ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))

                    .build();

            yuriOne =follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(135.000, 36.000),

                                    new Pose(90.000, 15.000)
                            )
                    ).setConstantHeadingInterpolation(Math.toRadians(0))

                    .build();

            curveToIntakeTwo = follower.pathBuilder().addPath(
                            new BezierCurve(
                                    new Pose(90.000, 15.000),
                                    new Pose(111.000, 33.000),
                                    new Pose(132.000, 24.000)
                            )
                    ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(297))

                    .build();

            intakeTwo = follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(132.000, 24.000),

                                    new Pose(135.000, 9.000)
                            )
                    ).setLinearHeadingInterpolation(Math.toRadians(297), Math.toRadians(270))

                    .build();

            yuriTwo = follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(135.000, 9.000),

                                    new Pose(90.000, 15.000)
                            )
                    ).setLinearHeadingInterpolation(Math.toRadians(270), Math.toRadians(0))

                    .build();

            intakeThree = follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(90.000, 15.000),

                                    new Pose(102.000, 60.000)
                            )
                    ).setConstantHeadingInterpolation(Math.toRadians(0))

                    .build();

            intakeThreeDrive = follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(102.000, 60.000),

                                    new Pose(138.000, 57.000)
                            )
                    ).setConstantHeadingInterpolation(Math.toRadians(0))

                    .build();

            yuriThree = follower.pathBuilder().addPath(
                            new BezierCurve(
                                    new Pose(138.000, 57.000),
                                    new Pose(105.000, 57.000),
                                    new Pose(84.500, 104.500)
                            )
                    ).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(90))

                    .build();
        }
    }



}
