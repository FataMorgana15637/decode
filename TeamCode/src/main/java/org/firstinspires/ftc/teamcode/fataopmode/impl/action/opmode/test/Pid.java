package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.BallyColour;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.GamepadFactory.button;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;

//@TeleOp
//@Configurable
public class Pid extends FataOpMode {
    public static double pos = 0;
    public static double posi = 0;
    public static double transfer = -0.3;

    @Override
    protected void onInit() {
        super.onInit();
        bally().resetEncoder();
        FataMain.setAllianceColor(AllianceColor.BLUE);
    }

    @Override
    protected void onGoGoGo() {
        super.onGoGoGo();

        button(() -> gamepad1.cross)
                .whenPressed(() -> BallyActions.setTarget(pos)
                        .then(BallyActions.setTransfer(-0.30)))
                .create().schedule();

        button(() -> gamepad1.triangle)
                .whenPressed(() -> BallyActions.setTarget(posi)
                        .then(BallyActions.setTransfer(-0.3)))
                        .create().schedule();

        button(() -> gamepad1.dpad_left)
                .whenPressed(() -> BallyActions.setPower(1))
                .whenReleased(() -> BallyActions.setPower(0))
                .create().schedule();

        button(() -> gamepad1.dpad_right)
                .whenPressed(() -> BallyActions.setPower(-0.3))
                .whenReleased(() -> BallyActions.setPower(0))
                .create().schedule();

        button(() -> gamepad1.dpad_up)
                .whenPressed(() -> BallyActions.setTransfer(transfer)).create().schedule();

        button(() -> gamepad1.right_bumper)
                .whenPressed(() -> IntakeActions.inhale())
                .whenReleased(() -> IntakeActions.chew())
                .create().schedule();

        button(() -> gamepad1.circle).whenPressed(() -> simply(() -> BallyColour.ONE.setBeam())).create().schedule();
        button(() -> gamepad1.square).whenPressed(() -> simply(() -> BallyColour.ONE.empty())).create().schedule();

//        button(() -> gamepad1.left_bumper)
//                .whenPressed(() ->
//                        BallyActions.setMode(CarouselMode.INTAKE)
//                                .also(simply(() -> IntakeConstants.intakeActionStop = false))
//                                .then(Actions.intakeTransferAction()))
//                .create().schedule();
    }
}
