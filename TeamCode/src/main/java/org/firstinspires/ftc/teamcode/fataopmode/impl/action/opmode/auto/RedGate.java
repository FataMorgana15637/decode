//package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.auto;
//
//import com.bylazar.configurables.annotations.Configurable;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.geometry.BezierCurve;
//import com.pedropathing.geometry.BezierLine;
//import com.pedropathing.geometry.Pose;
//import com.pedropathing.paths.PathChain;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
//import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
//import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
//import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
//import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriMode;
//import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;
//
//import java.nio.file.Paths;
//
//import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;
//import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
//import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.Lamlam.lamlam;
//import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;
//
//@Configurable
//
//@Autonomous(name = "RedGate", group = "auto")
//public class RedGate extends FataOpMode {
//
//    private Paths paths;
//
//    @Override
//    protected void onInit() {
//        bally().resetEncoder();
//        yuriach().resetImu();
//    }
//
//    @Override
//    protected void onInitLoop() {super.onInitLoop();}
//
//    @Override
//    protected void onGoGoGo(){
//        YuriActions.setMode(YuriMode.AUTO);
//        FataMain.setAllianceColor(AllianceColor.RED);
//        lamlam().changePipeline(0);
//        drive().setPose(new Pose(30.9,135.4,Math.toRadians(-90)).mirror());//(19, 121, Math.toRadians(143)));
//        paths = new RedGate().Paths(drive().secretAutoFunk());
//        yuriach().resetImu();
//        bally().resetEncoder();
//        YuriActions.setVelocity(YuriConstants.constantVelocity);
//        yuriach().lookForGoal = true;
//    }
//}
//public static class Paths {
//    private double velTolerence = 25;
//    private double headingTolerence = 8.5;
//    private double tVeltolerence = 0.89;
//    public PathChain getPattern;
//    public PathChain firstShoot;
//    public PathChain Intake1;
//    public PathChain ga;
//    public PathChain secShoot;
//    public PathChain intake2;
//    public PathChain haha;
//    public PathChain shoot3;
//
//    public Pose startPose = new Pose(30.9, 135.4).mirror();
//    public Pose obiliskPos = new Pose(45, 120).mirror();
//    public Pose firtYuri = new Pose(52, 100).mirror();
//    public Pose firtIntake = new Pose(43, 86).mirror();
//    public Pose gaa = new Pose(16, 84).mirror();
//    public Pose secYuri = new Pose(52,78).mirror();
//    public Pose secIntake = new Pose(45, 65).mirror();
//    public Pose secIntakeControlPos = new Pose(51, 60).mirror();
//    public Pose hahaPos = new Pose(9, 61).mirror();
//    public Pose thirdYuri = new Pose(55, 110).mirror();
//    public Pose thirdYuriControlPos = new Pose(28, 62).mirror();
//
//    public Paths(Follower follower) {
//        getPattern = follower.pathBuilder().addPath(
//                new BezierLine(
//                        startPose,
//                        obiliskPos
//                )).setConstantHeadingInterpolation(Math.toRadians(-90)).setVelocityConstraint(velTolerence).build();
//
//        firstShoot = follower.pathBuilder().addPath(
//                        new BezierLine(
//                                startPose,
//                                firtYuri
//                        )).setConstantHeadingInterpolation(Math.toRadians(-90)).setVelocityConstraint(velTolerence)
//                .setTValueConstraint(tVeltolerence).build();
//
//        Intake1 = follower.pathBuilder().addPath(
//                        new BezierLine(
//                                firtYuri,
//                                firtIntake
//                        )).setLinearHeadingInterpolation(Math.toRadians(-90), Math.toRadians(-7)).setVelocityConstraint(velTolerence)
//                .setHeadingConstraint(Math.toDegrees(headingTolerence)).setTValueConstraint(tVeltolerence)
//                .build();
//
//        ga = follower.pathBuilder().addPath(
//                        new BezierLine(
//                                firtIntake,
//                                gaa
//                        )).setConstantHeadingInterpolation(Math.toRadians(-7)).setVelocityConstraint(velTolerence)
//                .setTValueConstraint(tVeltolerence).build();
//
//        secShoot = follower.pathBuilder().addPath(
//                        new BezierLine(
//                                gaa,
//                                secYuri
//                        )).setLinearHeadingInterpolation(Math.toRadians(-7), Math.toRadians(-90)).setVelocityConstraint(velTolerence)
//                .setTValueConstraint(tVeltolerence).build();
//
//        intake2 = follower.pathBuilder().addPath(
//                        new BezierCurve(
//                                secYuri,
//                                secIntakeControlPos,
//                                secIntake
//                        )).setLinearHeadingInterpolation(Math.toRadians(-90) ,Math.toRadians(0)).setVelocityConstraint(velTolerence)
//                .setHeadingConstraint(Math.toDegrees(headingTolerence)).setTValueConstraint(tVeltolerence).build();
//
//        haha = follower.pathBuilder().addPath(
//                new BezierLine(
//                        secIntake,
//                        hahaPos
//                )).setConstantHeadingInterpolation(Math.toRadians(0)).setVelocityConstraint(velTolerence).build();
//
//
//
//        shoot3 = follower.pathBuilder().addPath(
//                        new BezierCurve(
//                                hahaPos,
//                                thirdYuriControlPos,
//                                thirdYuri
//                        )).setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(-90)).setVelocityConstraint(velTolerence)
//                .build();
//    }
//}
//}
//
