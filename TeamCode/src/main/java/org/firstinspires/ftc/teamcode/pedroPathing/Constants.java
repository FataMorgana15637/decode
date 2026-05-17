package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.control.FilteredPIDFCoefficients;
import com.pedropathing.control.PIDFCoefficients;
import com.pedropathing.control.PredictiveBrakingCoefficients;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.FollowerConstants;
import com.pedropathing.ftc.FollowerBuilder;
import com.pedropathing.ftc.drivetrains.MecanumConstants;
import com.pedropathing.ftc.localization.constants.PinpointConstants;
import com.pedropathing.paths.PathConstraints;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static Follower createAutoFollower(HardwareMap hardwareMap) {
        return new FollowerBuilder(autoFollowerConstants, hardwareMap)
                .pathConstraints(pathConstraints)
                .mecanumDrivetrain(driveConstants)
                .pinpointLocalizer(localizerConstants)
                .build();
    }

    public static Follower creatTeleOpFollower(HardwareMap hardwareMap) {
        return new FollowerBuilder(teleOpFollowerConstants, hardwareMap)
                .pathConstraints(pathConstraints)
                .mecanumDrivetrain(driveConstants)
                .pinpointLocalizer(localizerConstants)
                .build();
    }

    public static FollowerConstants autoFollowerConstants = new FollowerConstants()
            .mass(14)
//            .forwardZeroPowerAcceleration(-37.291995673747095)
//            .lateralZeroPowerAcceleration(-67.73587930184648)
//            .useSecondaryTranslationalPIDF(true)
            .useSecondaryHeadingPIDF(true)
//            .useSecondaryDrivePIDF(true)

//            .translationalPIDFCoefficients(new PIDFCoefficients(0.4,0,0,0))
//            .secondaryTranslationalPIDFCoefficients(new PIDFCoefficients(0.5, 0, 0.03, 0))

            .headingPIDFCoefficients(new PIDFCoefficients(3,0,0,0))
            .secondaryHeadingPIDFCoefficients(new PIDFCoefficients(1,0.0,0.1,0))

            .predictiveBrakingCoefficients(new PredictiveBrakingCoefficients(0.1, 0.14965232984566626, 0.0014859475743230959))
//            .drivePIDFCoefficients(new FilteredPIDFCoefficients(1, 0.0, 0.0, 0.1, 0))
//            .secondaryDrivePIDFCoefficients(new FilteredPIDFCoefficients(5 ,0.5,0.0001,0,0))

            .centripetalScaling(0.0);

    public static FollowerConstants teleOpFollowerConstants = new FollowerConstants()
            .mass(14)
            .forwardZeroPowerAcceleration(-37.291995673747095)
            .lateralZeroPowerAcceleration(-67.73587930184648)

            .useSecondaryTranslationalPIDF(true)
            .useSecondaryHeadingPIDF(true)
            .useSecondaryDrivePIDF(true)

            .translationalPIDFCoefficients(new PIDFCoefficients(0.4,0,0,0))
            .secondaryTranslationalPIDFCoefficients(new PIDFCoefficients(0.5, 0, 0.03, 0))

            .headingPIDFCoefficients(new PIDFCoefficients(4,0,0,0))
            .secondaryHeadingPIDFCoefficients(new PIDFCoefficients(7,0,0.1,0))

            .drivePIDFCoefficients(new FilteredPIDFCoefficients(0.004, 0.0, 0.0, 0, 0))
            .secondaryDrivePIDFCoefficients(new FilteredPIDFCoefficients(0.005,0.001,0,0,0))

            .centripetalScaling(0.00);

    public static PathConstraints pathConstraints = new PathConstraints(0.99, 100 ,1 ,1);



    public static MecanumConstants driveConstants = new MecanumConstants()
            .maxPower(1)
            .rightFrontMotorName("rf")
            .rightRearMotorName("rb")
            .leftRearMotorName("lb")
            .leftFrontMotorName("lf")
            .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)
            .leftRearMotorDirection(DcMotorSimple.Direction.REVERSE)
            .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD)
            .rightRearMotorDirection(DcMotorSimple.Direction.FORWARD)
            .xVelocity(69.47713152066929)
            .yVelocity(26.974125659371925);

    public static PinpointConstants localizerConstants = new PinpointConstants()
            .forwardPodY(-7.26377)
            .strafePodX(4.724)
            .distanceUnit(DistanceUnit.INCH)
            .hardwareMapName("pinpoint")
            .encoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD)
            .forwardEncoderDirection(GoBildaPinpointDriver.EncoderDirection.REVERSED)
            .strafeEncoderDirection(GoBildaPinpointDriver.EncoderDirection.REVERSED);

}
