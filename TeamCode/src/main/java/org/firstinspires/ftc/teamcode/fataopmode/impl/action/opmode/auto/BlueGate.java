package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.auto;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.pedropathing.math.Vector;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.Actions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.autoAction.AutoActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.CarouselMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.actions.LamlamActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.HoodPos;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.*;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.action.DriveActions.follow;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.Lamlam.lamlam;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;

@Configurable

@Autonomous(name = "blueGate" , group = "auto")
public class BlueGate extends FataOpMode {
    //   8.6 inc מהגב לאיסוף
//   30.9 מהקצה לצד
    private Paths paths;
    private double distance;
//    private Follower follower;

    @Override
    protected void onInit() {
        bally().resetEncoder();
        yuriach().resetImu();
//        follower = Constants.createAutoFollower(FataMain.getCurrentOpMode().hardwareMap);
    }

    @Override
    protected void onInitLoop() {
        super.onInitLoop();
    }

    @Override
    protected void onGoGoGo() {
        YuriActions.setMode(YuriMode.AUTO);
        FataMain.setAllianceColor(AllianceColor.BLUE);
        lamlam().changePipeline(0);
        drive().setPose(new Pose(30.9,135.4,Math.toRadians(-90)));//(19, 121, Math.toRadians(143)));
        paths = new Paths(drive().secretAutoFunk());
        yuriach().resetImu();
        bally().resetEncoder();
        YuriActions.setVelocity(YuriConstants.constantVelocity);
        yuriach().lookForGoal = true;

//        follow(paths.getPattern)
//                .then(simply(() -> {
//                    lamlam().changePipeline(0);
//                    yuriach().lookForGoal = false;
//                }))
//                .waitUntil(() -> !drive().isFollowing())
//                .then(delay(200))
//                .then(lazy(() -> simply(() -> bally().setFildPattern(lamlam().getFieldArray()))))
//                .then(LamlamActions.ChangePipeline(5))

        follow(paths.firstShoot)
                .then(simply(() -> {
                    LamlamActions.ChangePipeline(5);
                    yuriach().lookForGoal = true;
                }))
                .then(IntakeActions.constansSpeed()
                        .then(YuriActions.setVelocity(YuriConstants.constantVelocity)))
                .waitUntil(() -> !drive().isFollowing())
//                .also(BallyActions.setTransfer(-0.3))
//                .then(lazy(() -> AutoActions.yuri(new  boolean[] {true, false, false})))//new boolean[] {false ,true ,false})))
                .then(lazy( () -> simply(() -> IntakeConstants.intakeActionStop = true)
                                .then(IntakeActions.constansSpeed())
                                .then(BallyActions.setMode(CarouselMode.SHOOT))
                                .then(Actions.yuriTransferAction())
//                                .then(BallyActions.setTransfer(-0.3))
//                                .then(YuriActions.setVelocity(yuri().getCalcVelocity()))
//                                .also(YuriActions.setHood(HoodPos.AUTO))
//                                .then(delay(150))

//                                .then(Actions.yuriTransferAction(new boolean[] {true, false, false}))
                ))
                .then(simply(() -> IntakeConstants.intakeActionStop = false))
                .then(follow(paths.intake2))
                .then(BallyActions.setTarget(BallyConstants.slotZero))
                .waitUntil(() -> bally().isAlmostInPosition(20))
                .then(YuriActions.setVelocity(0))

                .waitUntil(() -> !drive().isFollowing() || drive().getPose().distanceFrom(new Pose(45, 65)) < 3)
                .then(follow(paths.haha, 0.4))
                .then(AutoActions.intake().timeout(3700))

                .then(simply(() -> IntakeConstants.intakeActionStop = true))
                .then(follow(paths.shoot3))
                .then(YuriActions.setVelocity(YuriConstants.constantVelocity))
//                        .also(IntakeActions.spit())
                .waitUntil(() -> !drive().isFollowing())
//                .then(BallyActions.setTransfer(-0.3))
//                .then(lazy(() -> AutoActions.yuri(new boolean[] {false, false, true}))).schedule();//new boolean[] {false, false, true})))
                .then(lazy( () -> simply(() -> IntakeConstants.intakeActionStop = true)
                                .then(IntakeActions.constansSpeed())
                                .then(BallyActions.setMode(CarouselMode.SHOOT))
                                .then(Actions.yuriTransferAction())
//                                .then(BallyActions.setTransfer(-0.3))
//                                .then(YuriActions.setVelocity(yuri().getCalcVelocity()))
//                                .also(YuriActions.setHood(HoodPos.AUTO))
//                                .then(delay(150))
//                                .then(Actions.yuriTransferAction(new boolean[] {false, false, true}))
                ))
                .then(simply(() -> IntakeConstants.intakeActionStop = false))
                .then(follow(paths.Intake1))
                .then(BallyActions.setTarget(BallyConstants.slotZero))
                .waitUntil(() -> !drive().isFollowing() && bally().isAlmostInPosition(20))
                .then(follow(paths.ga, 0.45))
                .then(AutoActions.intake().timeout(3500))

                .then(simply(() -> IntakeConstants.intakeActionStop = true))
                .then(follow(paths.secShoot))
                .then(YuriActions.setVelocity(YuriConstants.constantVelocity))
                .waitUntil(() -> !drive().isFollowing())
                .then(lazy(() -> simply(() -> IntakeConstants.intakeActionStop = true)
                        .then(IntakeActions.constansSpeed())
                        .then(BallyActions.setMode(CarouselMode.SHOOT))
                        .then(Actions.yuriTransferAction())))
//                .then(lazy(() -> AutoActions.yuri(new boolean[] {false, true, false})))// new boolean[] {false, true, false})))
                .schedule();
    }

    @Override
    protected void onPlayLoop() {
        super.onPlayLoop();
        FataMain.drawCurrent();
        FataMain.getTelemetry().update();
//        FataMain.gi4gg+retTelemetry().addData("is besy", drive().isFollowing());
//        FataMain.getTelemetry().addData("cordenetSystem", drive().getPose().getCoordinateSystem());
    }

    public static class Paths {
        private double velTolerence = 25;
        private double headingTolerence = 12;
        private double tVeltolerence = 0.4;
        public PathChain getPattern;
        public PathChain firstShoot;
        public PathChain Intake1;
        public PathChain ga;
        public PathChain secShoot;
        public PathChain intake2;
        public PathChain haha;
        public PathChain shoot3;
        public PathChain gatePath;

        public Pose startPose = new Pose(30.9, 135.4);
        public Pose obiliskPos = new Pose(45, 120);
        public Pose firtYuri = new Pose(52, 100);
        public Pose firtIntake = new Pose(43, 86);
        public Pose gaa = new Pose(14.5, 84);
        public Pose secYuri = new Pose(58,78);
        public Pose secIntake = new Pose(45, 65);
        public Pose secIntakeControlPos = new Pose(51, 60);
        public Pose hahaPos = new Pose(7.5, 61);
        public Pose thirdYuri = new Pose(61, 68);
        public Pose gate = new Pose(10, 75);
        public Pose gateControlPOint = new Pose(30, 65);
        public Pose thirdYuriControlPos = new Pose(28, 62);

        public Paths(Follower follower) {
            getPattern = follower.pathBuilder().addPath(
                    new BezierLine(
                            startPose,
                            obiliskPos
                    )).setConstantHeadingInterpolation(Math.toRadians(90)).setVelocityConstraint(velTolerence).build();

            firstShoot = follower.pathBuilder().addPath(
                            new BezierLine(
                                    startPose,
                                    firtYuri
                            )).setConstantHeadingInterpolation(Math.toRadians(-90)).setVelocityConstraint(velTolerence)
                    .setTValueConstraint(tVeltolerence).build();

            Intake1 = follower.pathBuilder().addPath(
                            new BezierLine(
                                    thirdYuri,
                                    firtIntake
                            )).setLinearHeadingInterpolation(Math.toRadians(120), Math.toRadians(173)).setVelocityConstraint(velTolerence)
                    .setHeadingConstraint(Math.toDegrees(headingTolerence)).setTValueConstraint(tVeltolerence)
                    .build();

            ga = follower.pathBuilder().addPath(
                            new BezierLine(
                                    firtIntake,
                                    gaa
                            )).setConstantHeadingInterpolation(Math.toRadians(173)).setVelocityConstraint(velTolerence)
                    .setTValueConstraint(tVeltolerence).build();

            secShoot = follower.pathBuilder().addPath(
                            new BezierLine(
                                    gaa,
                                    secYuri
                            )).setLinearHeadingInterpolation(Math.toRadians(173), Math.toRadians(120)).setVelocityConstraint(velTolerence)
                    .setTValueConstraint(tVeltolerence).build();

            intake2 = follower.pathBuilder().addPath(
                            new BezierCurve(
                                    secYuri,
                                    secIntakeControlPos,
                                    secIntake
                            )).setLinearHeadingInterpolation(Math.toRadians(-90) ,Math.toRadians(-173)).setVelocityConstraint(velTolerence)
                    .setHeadingConstraint(Math.toDegrees(headingTolerence)).setTValueConstraint(tVeltolerence).build();

            haha = follower.pathBuilder().addPath(
                    new BezierLine(
                            secIntake,
                            hahaPos
                    )).setConstantHeadingInterpolation(Math.toRadians(-173)).setVelocityConstraint(velTolerence).build();



            shoot3 = follower.pathBuilder().addPath(
                            new BezierLine(
                                    gate,
                                    thirdYuri
                            )).setLinearHeadingInterpolation(Math.toRadians(-173), Math.toRadians(120)).setVelocityConstraint(velTolerence)
                    .build();

            gatePath = follower.pathBuilder().addPath(
                    new BezierCurve(
                            hahaPos,
                            gateControlPOint,
                            gate
                    )
            ).setConstantHeadingInterpolation(-173).build();
        }
    }
}

