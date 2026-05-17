package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.action;

import com.pedropathing.paths.Path;
import com.pedropathing.paths.PathChain;
import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;

public class DriveActions {
    public static Action follow(Path path) {
        return new FollowPathAction(path);
    }

    public static Action follow(Path path, boolean holdPoint) {
        return new FollowPathAction(path);
    }

    public static Action follow(PathChain path) {
        return new FollowPathAction(path);
    }

    public static Action follow(PathChain path, boolean holdPoint) {
        return new FollowPathAction(path);
    }

    public static Action follow(PathChain pathChain, double maxPower) { return new FollowPathAction(pathChain, maxPower); }

    public static Action followAndWait(Path path) {
        return new FollowAndWaitAction(path);
    }

    public static Action followAndWait(PathChain path) {
        return new FollowAndWaitAction(path);
    }

    public static Action followAndWait(PathChain pathChain, double maxPower) { return new FollowAndWaitAction(pathChain, maxPower); }
}
