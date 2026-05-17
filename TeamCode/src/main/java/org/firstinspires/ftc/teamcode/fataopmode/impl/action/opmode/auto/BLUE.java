package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.auto;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.action.DriveActions.follow;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem.yuriach;

@Autonomous(name = "Blue", group = "Autonomous")
@Configurable // Panels
public class BLUE extends FataOpMode {
    private Paths paths; // Paths defined in the Paths class

    @Override
    public void onInit() {
        bally().resetEncoder();
        yuriach().resetImu();
        drive().setPose(new Pose(57,8,Math.toRadians(90)));

        paths = new Paths(drive().secretAutoFunk()); // Build paths

    }

    @Override
    public void onGoGoGo() {
        FataMain.setAllianceColor(AllianceColor.BLUE);
        drive().setPose(new Pose(57,8,Math.toRadians(90)));//(19, 121, Math.toRadians(143)));
        yuriach().resetImu();
        bally().resetEncoder();
        yuriach().lookForGoal = true;
        follow(paths.Path1)
                .schedule();
    }


    public static class Paths {
        public PathChain Path1;

        public Paths(Follower follower) {
            Path1 = follower.pathBuilder().addPath(
                            new BezierLine(
                                    new Pose(57.000, 8.000),

                                    new Pose(57.000, 36.000)
                            )

                    ).setConstantHeadingInterpolation(Math.toRadians(90))

                    .build();
        }
    }
}
