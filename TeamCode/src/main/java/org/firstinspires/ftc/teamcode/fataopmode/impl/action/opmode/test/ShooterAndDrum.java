package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action.BallyActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.action.IntakeActions;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.GamepadFactory.button;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem.yuri;

@Configurable
@TeleOp
public class ShooterAndDrum extends FataOpMode {
    public static double drumSpeed = 0.8;
    @Override
    protected void onGoGoGo(){
        FataMain.setAllianceColor(AllianceColor.RED);
        button(() -> gamepad1.right_bumper).whenPressed(() ->
                        YuriActions.setVelocity(yuri().getCalcVelocity())
                        .waitUntil(() -> yuri().isInVelocity())
                .also(BallyActions.setTransfer(BallyConstants.transferTransferSpeed))
                                .also(IntakeActions.constansSpeed())
                                .also(BallyActions.setTarget(bally().getEmptyCell()))
                                .stopWhen(() -> bally().getEmptyCell() == -1)

                )
                .whenReleased(() ->
                        BallyActions.setPower(0)
                        .also(BallyActions.setTransfer(0))
                        .also(YuriActions.setVelocity(0))
                ).create().schedule();
    }

}
