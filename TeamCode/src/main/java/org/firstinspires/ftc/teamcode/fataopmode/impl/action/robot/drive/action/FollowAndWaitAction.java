package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.action;

import com.pedropathing.paths.Path;
import com.pedropathing.paths.PathChain;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.list.SequentialActionListRunner;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;

public class FollowAndWaitAction extends SequentialActionListRunner {
    FollowAndWaitAction(Path path) {
        super(
                simply(() -> drive().follow(path))
                        .waitUntil(() -> !drive().isFollowing())
        );
    }

    FollowAndWaitAction(PathChain pathChain) {
        super(
                simply(() -> drive().follow(pathChain))
                        .waitUntil(() -> !drive().isFollowing())
        );
    }

    FollowAndWaitAction(PathChain pathChain, double maxPower) {
        super(
                simply(() -> drive().follow(pathChain, maxPower))
                        .waitUntil(() -> !drive().isFollowing())
        );
    }


}
