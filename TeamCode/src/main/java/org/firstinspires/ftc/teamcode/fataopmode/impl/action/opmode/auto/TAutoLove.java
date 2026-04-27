package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.bylazar.configurables.annotations.Configurable;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.follower.Follower;
import com.pedropathing.paths.PathChain;
import com.pedropathing.geometry.Pose;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.autoAction.AutoActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.autoAction.AutoActions.yuri;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.action.DriveActions.follow;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;

@Autonomous(name = "12auto", group = "Autonomous")
@Configurable
public class TAutoLove extends FataOpMode {
    private Paths paths;

    @Override
    public void onInit() {
        paths = new Paths(drive().secretAutoFunk());
        FataMain.setAllianceColor(AllianceColor.BLUE);
    }

    @Override
    public void onGoGoGo() {
        drive().setPose(paths.startPos);
        bally().resetEncoder();
        yuriach().resetImu();

        follow(paths.firstShoot)
                .then(YuriActions.setVelocity(YuriConstants.constantVelocity))
                .then(IntakeActions.constansSpeed())
                .waitUntil(() -> !drive().isFollowing())
                .then(AutoActions.yuri(new boolean[] {true, false, false}))
                .then(follow(paths.firstIntake))
                .then(YuriActions.setVelocity(0))
                .then(AutoActions.intake().timeout(2000))
                .then(follow(paths.secShoot))
                .then(YuriActions.setVelocity(YuriConstants.constantVelocity))
                .waitUntil(() -> !drive().isFollowing())
                .then(AutoActions.yuri(new boolean[] {false, false, true}))
                .then(follow(paths.secIntakePt1))
                .then(YuriActions.setVelocity(0))
                .waitUntil(() -> !drive().isFollowing())
                .then(follow(paths.secIntakePt2))
                .then(AutoActions.intake().timeout(3000))
                .then(follow(paths.thirdShoot))
                .then(YuriActions.setVelocity(YuriConstants.constantVelocity))
                .waitUntil(() -> !drive().isFollowing())
                .then(AutoActions.yuri(new boolean[] {false, true, false}))
                .then(follow(paths.thirdIntakePt1))
                .then(YuriActions.setVelocity(0))
                .waitUntil(() -> !drive().isFollowing())
                .then(follow(paths.thirdIntakePt2))
                .then(AutoActions.intake().timeout(3000))
                .then(follow(paths.forthShootPt1))
                .then(YuriActions.setVelocity(YuriConstants.constantVelocity))
                .waitUntil(() -> !drive().isFollowing())
                .then(follow(paths.forthShootPt2))
                .waitUntil(() -> !drive().isFollowing())
                .then(AutoActions.yuri(new boolean[] {true, false, false}))
                .then(YuriActions.setVelocity(0))
                .schedule();

    }

    @Override
    protected void onPlayLoop() {
        super.onPlayLoop();
        FataMain.drawCurrent();
    }

    public static class Paths {
        public PathChain firstShoot;
        public PathChain firstIntake;
        public PathChain secShoot;
        public PathChain secIntakePt1;
        public PathChain secIntakePt2;
        public PathChain thirdShoot;
        public PathChain thirdIntakePt1;
        public PathChain thirdIntakePt2;
        public PathChain forthShootPt1;
        public PathChain forthShootPt2;

        public Pose startPos = new Pose(30.9, 135.4, Math.toRadians(-90));
        public Pose firstPeu = new Pose(50, 82);
        public Pose firstEat = new Pose(15, 78);
        public Pose secPeu = new Pose(51, 78);
        public Pose secEatOno = new Pose(42, 60);
        public Pose secEatDos = new Pose(8, 60);
        public Pose thirdPeu = new Pose(60, 70);
        public Pose thirdEatOno = new Pose(40, 35);
        public Pose thirdEatDos = new Pose(8, 35);
        public Pose forthPeuOno = new Pose(15, 43);
        public Pose forthPeuDos = new Pose(52, 110);


        public Paths(Follower follower) {
            firstShoot = follower.pathBuilder().addPath(
                            new BezierLine(
                                    startPos,
                                    firstPeu
                            )).setLinearHeadingInterpolation(Math.toRadians(-90), Math.toRadians(180))
                    .build();

            firstIntake = follower.pathBuilder().addPath(
                            new BezierLine(
                                    firstPeu,
                                    firstEat
                            )).setConstantHeadingInterpolation(Math.toRadians(180))
                    .build();

            secShoot = follower.pathBuilder().addPath(
                            new BezierLine(
                                    firstEat,
                                    secPeu
                            )).setConstantHeadingInterpolation(Math.toRadians(180))
                    .build();

            secIntakePt1 = follower.pathBuilder().addPath(
                            new BezierLine(
                                    secPeu,
                                    secEatOno
                            )).setConstantHeadingInterpolation(Math.toRadians(180))

                    .build();

            secIntakePt2 = follower.pathBuilder().addPath(
                            new BezierLine(
                                    secEatOno,
                                    secEatDos
                            )).setTangentHeadingInterpolation()
                    .build();

            thirdShoot = follower.pathBuilder().addPath(
                            new BezierCurve(
                                    secEatDos,
                                    new Pose(30, 58),
                                    thirdPeu
                            )).setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(250))
                    .build();

            thirdIntakePt1 = follower.pathBuilder().addPath(
                            new BezierLine(
                                    thirdPeu,
                                    thirdEatOno
                            )).setLinearHeadingInterpolation(Math.toRadians(250), Math.toRadians(180))
                    .build();

            thirdIntakePt2 = follower.pathBuilder().addPath(
                            new BezierLine(
                                    thirdEatOno,
                                    thirdEatDos
                            )).setTangentHeadingInterpolation()
                    .build();

            forthShootPt1 = follower.pathBuilder().addPath(
                            new BezierLine(
                                    thirdEatDos,
                                    forthPeuOno
                            )).setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(-120))
                    .build();

            forthShootPt2 = follower.pathBuilder().addPath(
                            new BezierLine(
                                    forthPeuOno,
                                    forthPeuDos
                            )
                    ).setConstantHeadingInterpolation(Math.toRadians(-120))

                    .build();
        }
    }
}