package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.math.Vector;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.PathBuilder;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.PoseHistory;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.OpModeType;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.Subsystem;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

import java.util.function.Consumer;
import java.util.function.Function;


@Configurable
public class DriveSubsystem implements Subsystem {
    private static final DriveSubsystem driveSubsystem = new DriveSubsystem();
    private DriveSubsystem() {}

    private boolean isEnabled = true;
    private volatile boolean auto = true;

    public static DriveSubsystem drive() {
        return driveSubsystem;
    }

    private volatile Follower autoFollower;
    private volatile Follower teleOpFollower;
    public final Object objectLock = new Object();
    public volatile boolean runningThread = false;
    public volatile long loopTimeThread;
    private long loopTime;
    private boolean isBusy = false;
    private boolean isDone = false;

    private Pose pose = new Pose(0,0,0);
    private Pose lastPos = new Pose(0,0,0);

    private Thread thread;

    @Override
    public void hardwareInit() {
        autoFollower = Constants.createAutoFollower(FataMain.getCurrentOpMode().hardwareMap);
        autoFollower.activateAllPIDFs();
        teleOpFollower = Constants.creatTeleOpFollower(FataMain.getCurrentOpMode().hardwareMap);
        teleOpFollower.activateAllPIDFs();
    }

    @Override
    public void opModeInit() {
        auto = FataMain.getCurrentOpMode().getType() == OpModeType.AUTONOMOUS;
        loopTimeThread = System.currentTimeMillis();
        isDone = false;

        thread = new Thread(this::_update);
        thread.start();
    }

    private void _update() {
        while (!isDone) {
            synchronized (objectLock) {
                long startTime = System.currentTimeMillis();
//                if (!auto) teleOpFollower.update();
                /*else*/ autoFollower.update();

                runningThread = true;
                loopTimeThread = System.currentTimeMillis() - startTime;
            }

            try {
                Thread.sleep(4);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public void update() {
//        if (!auto) teleOpFollower.update();
//        else autoFollower.update();

        lastPos = pose;

        doSyncFollower(f -> {
            pose = f.getPose();
            isBusy = f.isBusy();
            loopTime = loopTimeThread;
        });
        FataMain.getTelemetry().addData("pose", pose);
//        FataMain.getTelemetry().addData("loopTime", loopTime);
//        FataMain.getTelemetry().addData("getHeadingDeg", Math.toDegrees(pose.getHeading()));
//        FataMain.getTelemetry().addData("getHeadingRads", pose.getHeading());
    }

    public synchronized void doSyncFollower(Consumer<Follower> consumer){
        synchronized (objectLock){
            consumer.accept(
                    FataMain.getCurrentOpMode().getType() == OpModeType.AUTONOMOUS ?
                            autoFollower :autoFollower/* teleOpFollower*/);
        }
    }

    public synchronized <T> T withSyncFollower(Function<Follower, T> consumer){
        synchronized (objectLock) {
            return consumer.apply(
                    FataMain.getCurrentOpMode().getType() == OpModeType.AUTONOMOUS ?
                            autoFollower : autoFollower/*teleOpFollower*/);
        }
    }

    @Override
    public void stop() {
        isDone = true;
    }

    @Override
    public boolean isEnabled() {
        return isEnabled;
    }

    public void brakeMotor() {
//        lf.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        lb.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        rf.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        rb.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void setHeading(double angle){
        doSyncFollower(follower -> follower.setHeading(angle));
//        doSyncFollower().setHeading(angle);
    }

    public double getHeading() {
        return pose.getHeading();
    }

    public void setPose(Pose pose) {
        doSyncFollower(follower -> follower.setPose(pose));
//        if (!auto) teleOpFollower.setPose(pose);
//        else autoFollower.setPose(pose);
    }

    public Pose getPose(){
        return pose;
    }

    public double getX(){
        return pose.getX();
    }

    public double getY(){
        return pose.getY();
    }

    public Pose getLastPos() {
        return lastPos;
    }

    public void breakFollowing() {
        if (FataMain.getCurrentOpMode().getType() == OpModeType.AUTONOMOUS) {
            autoFollower.breakFollowing();
        } else {
            teleOpFollower.breakFollowing();
        }
    }

    public boolean isFollowing() {
        return isBusy;
    }

    public void setTeleOpDrive(double forwared, double streff, double heading, boolean notFildOriented) {
        doSyncFollower(follower -> follower.setTeleOpDrive(forwared, streff, heading, notFildOriented));
//        throw new IllegalArgumentException("set teleop drive");
//        teleOpFollower.setTeleOpDrive(forwared, streff, heading, notFildOriented);
    }

    public void startTeleOpDrive() {
//        teleOpFollower.startTeleopDrive();
        doSyncFollower(follower -> follower.startTeleopDrive());
    }

    public PathBuilder addPath(BezierLine bezierLine) {
//        return teleOpFollower.pathBuilder().addPath(bezierLine);
        return withSyncFollower(follower -> follower.pathBuilder().addPath(bezierLine));
    }

    public PathBuilder addPath(BezierCurve bezierCurve) {
//        return teleOpFollower.pathBuilder().addPath(bezierCurve);
        return withSyncFollower(follower -> follower.pathBuilder().addPath(bezierCurve));
    }

    public void follow(Path path) {
//        if (FataMain.getCurrentOpMode().getType() == OpModeType.AUTONOMOUS) {
//            autoFollower.followPath(path);
//        } else {
//            teleOpFollower.followPath(path);
//        }
        doSyncFollower(follower -> follower.followPath(path));
    }

    public void follow(PathChain path) {
//        if (FataMain.getCurrentOpMode().getType() == OpModeType.AUTONOMOUS) {
//            autoFollower.followPath(path);
//        } else {
//            teleOpFollower.followPath(path);
//        }
        doSyncFollower(follower -> follower.followPath(path));
    }

    public void follow(PathChain path, double maxPower) {
//        if (FataMain.getCurrentOpMode().getType() == OpModeType.AUTONOMOUS) {
//            autoFollower.followPath(path, maxPower, true);
//        } else {
//            teleOpFollower.followPath(path, maxPower, true);
//        }
        doSyncFollower(follower -> follower.followPath(path, maxPower, true));
    }

    public Vector getVelocity(){
//        return autoFollower.getVelocity();
        return withSyncFollower(follower -> follower.getVelocity());
    }

    public PoseHistory getPoseHistory() {
//        return autoFollower.getPoseHistory();
        return withSyncFollower(follower -> follower.getPoseHistory());
    }

    public Follower secretAutoFunk() {
//        return autoFollower;
        return withSyncFollower(follower -> follower);
    }
}
