package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.auto;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.follower.Follower;
import com.pedropathing.paths.PathChain;
import com.pedropathing.geometry.Pose;
import com.pedropathing.geometry.BezierCurve;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.autoAction.AutoActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.actions.LamlamActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;


import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.*;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.lazy;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.action.DriveActions.follow;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.Lamlam.lamlam;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;

@Autonomous(name = "12BallHopeFor", group = "Autonomous")
@Configurable
public class R2D2 extends FataOpMode {
    private Paths paths;

    @Override
    public void onInit() {
        FataMain.setAllianceColor(AllianceColor.BLUE);
        bally().resetEncoder();
        yuriach().resetImu();
    }

    @Override
    public void onGoGoGo() {
        FataMain.setAllianceColor(AllianceColor.BLUE);
        drive().setPose(new Pose(30.9, 135.4, Math.toRadians(-90)));
        paths = new Paths(drive().secretAutoFunk());
        yuriach().resetImu();
        bally().resetEncoder();
        YuriActions.setVelocity(YuriConstants.AnearVelocity);
//        yuriach().lookForGoal = true;

        simply(() -> {
//            yuriach().lookForGoal = false;
            lamlam().changePipeline(0);
        })
                .then(follow(paths.firstShoot))
                .then(IntakeActions.constansSpeed())
                .then(YuriActions.setVelocity(YuriConstants.constantVelocity))
                .waitUntil(() -> !drive().isFollowing())
                .then(BallyActions.setPower(0.2)) //new boolean[] {false ,true ,false})))

                .then(simply(() -> IntakeConstants.intakeActionStop = false))
                .then(follow(paths.firstIntake))
                .then(BallyActions.setTarget(BallyConstants.slotZero))
                .waitUntil(() -> bally().isAlmostInPosition(20))
                .then(YuriActions.setVelocity(1000))
                .waitUntil(() -> !drive().isFollowing())
                .then(AutoActions.intake().timeout(3500))

                .then(simply(() -> IntakeConstants.intakeActionStop = true))
                .then(follow(paths.secShoot))
                .then(YuriActions.setVelocity(YuriConstants.constantVelocity))
                .waitUntil(() -> !drive().isFollowing())
                .then(lazy(() -> AutoActions.yuri(new boolean[]{false, false, true})))

                .then(simply(() -> follow(paths.goToSecIntake)))
                .waitUntil(() -> !drive().isFollowing())

                .then(simply(() -> IntakeConstants.intakeActionStop = false))
                .then(follow(paths.secIntake))
                .then(BallyActions.setTarget(BallyConstants.slotZero))
                .waitUntil(() -> !drive().isFollowing() && bally().isAlmostInPosition(20))
                .then(AutoActions.intake().timeout(3500))

                .then(simply(() -> IntakeConstants.intakeActionStop = true))
                .then(follow(paths.Shoot3))
                .then(YuriActions.setVelocity(YuriConstants.constantVelocity))
                .waitUntil(() -> !drive().isFollowing())
                .then(lazy(() -> AutoActions.yuri(new boolean[]{false, true, false})))// new boolean[] {false, true, false})))
                .schedule();

    }

    public static class Paths {
        public PathChain firstShoot;
        public PathChain firstIntake;
        public PathChain secShoot;
        public PathChain goToSecIntake;
        public PathChain secIntake;
        public PathChain Shoot3;
        public PathChain goTo3Intake;
        public PathChain Intake3;
        public PathChain finalShoot;

        public Pose startPose = new Pose(30.9, 135.4);
        public Pose firstshoot = new Pose(30.9, 82); //   50,82
        public Pose firstintake = new Pose(15.000, 78.000);
        public Pose secshoot = new Pose(51.000, 78.000);
        public Pose gotoSecIntake = new Pose(42.000, 60.000);
        public Pose secintake = new Pose(8.000, 60.000);

        public Paths(Follower follower) {
            firstShoot = follower.pathBuilder().addPath(
                            new BezierLine(
                                    startPose,
                                    firstshoot
                            )).setLinearHeadingInterpolation(Math.toRadians(-90), Math.toRadians(180))
                    .build();


            firstIntake = follower.pathBuilder().addPath(
                            new BezierLine(
                                    firstshoot,
                                    firstintake
                            )).setConstantHeadingInterpolation(Math.toRadians(180))
                    .build();

            secShoot = follower.pathBuilder().addPath(
                            new BezierLine(
                                    firstintake,
                                    secshoot
                            )).setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(-90))
                    .build();

            goToSecIntake = follower.pathBuilder().addPath(
                            new BezierLine(
                                    secshoot,
                                    gotoSecIntake
                            )).setLinearHeadingInterpolation(Math.toRadians(-90), Math.toRadians(180))

                    .build();

            secIntake = follower.pathBuilder().addPath(
                            new BezierLine(
                                    gotoSecIntake,
                                    secintake
                            )).setTangentHeadingInterpolation()

                    .build();

            Shoot3 = follower.pathBuilder().addPath(
                            new BezierCurve(
                                    new Pose(8.000, 60.000),
                                    new Pose(30.327, 58.565),
                                    new Pose(62.000, 70.000)
                            )
                    ).setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(250))

                    .build();

            goTo3Intake = follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(62.000, 70.000),

                                    new Pose(40.000, 35.000)
                            )
                    ).setLinearHeadingInterpolation(Math.toRadians(250), Math.toRadians(180))

                    .build();

            Intake3 = follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(40.000, 35.000),

                                    new Pose(10.000, 35.000)
                            )
                    ).setTangentHeadingInterpolation()

                    .build();

            finalShoot = follower.pathBuilder().addPath(
                            new BezierCurve(
                                    new Pose(10.000, 35.000),
                                    new Pose(24.376, 34.093),
                                    new Pose(60.000, 101.700)
                            )
                    ).setTangentHeadingInterpolation()
                    .setReversed()
                    .build();
        }
    }
}