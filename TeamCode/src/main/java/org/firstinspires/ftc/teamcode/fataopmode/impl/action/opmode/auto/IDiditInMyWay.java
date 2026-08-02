package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.auto;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;

public class IDiditInMyWay extends FataOpMode {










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

        public Paths(Follower follower) {
            firstShoot = follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(30.9,135.4),

                                    new Pose(50.000, 82.000)
                            )
                    ).setLinearHeadingInterpolation(Math.toRadians(-90), Math.toRadians(180))

                    .build();

            firstIntake = follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(50.000, 82.000),

                                    new Pose(15.000, 78.000)
                            )
                    ).setConstantHeadingInterpolation(Math.toRadians(180))

                    .build();

            secShoot = follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(15.000, 78.000),

                                    new Pose(51.000, 78.000)
                            )
                    ).setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(-90))

                    .build();

            goToSecIntake = follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(51.000, 78.000),

                                    new Pose(42.000, 60.000)
                            )
                    ).setLinearHeadingInterpolation(Math.toRadians(-90), Math.toRadians(180))

                    .build();

            secIntake = follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(42.000, 60.000),

                                    new Pose(8.000, 60.000)
                            )
                    ).setTangentHeadingInterpolation()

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

