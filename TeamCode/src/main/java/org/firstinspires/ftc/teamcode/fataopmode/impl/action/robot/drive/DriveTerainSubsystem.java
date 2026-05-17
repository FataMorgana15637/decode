package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.Subsystem;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

public class DriveTerainSubsystem implements Subsystem {
    private DriveTerainSubsystem() {}

    private static DriveTerainSubsystem driveTerainSubsystem = new DriveTerainSubsystem();

    public static DriveTerainSubsystem drive() {
        return driveTerainSubsystem;
    }

    private boolean isEnable = true;

    private Follower autoFoll;
    private Follower teleFoll;

    private Pose pose = new Pose(0,0,0);
    private Pose lastPos = new Pose(0,0,0);

    @Override
    public void hardwareInit() {
        autoFoll = Constants.createAutoFollower(FataMain.getCurrentOpMode().hardwareMap);
        autoFoll.activateAllPIDFs();
        teleFoll = Constants.creatTeleOpFollower(FataMain.getCurrentOpMode().hardwareMap);
        teleFoll.activateAllPIDFs();
    }

    @Override
    public void opModeInit() {}

    @Override
    public void update() {
        lastPos = pose;
        pose = autoFoll.getPose();
    }

    @Override
    public void stop() {}

    @Override
    public boolean isEnabled() {
        return isEnable;
    }

    public void setPose(Pose pose) {
        autoFoll.setPose(pose);
    }

    public void follow(PathChain pathChain) {
        autoFoll.followPath(pathChain);
    }

    public Follower getAutoFoll() {
        return autoFoll;
    }
}
