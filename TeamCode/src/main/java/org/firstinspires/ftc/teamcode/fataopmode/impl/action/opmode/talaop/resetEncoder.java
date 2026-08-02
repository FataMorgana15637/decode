package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.talaop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem.bally;

//@TeleOp
public class resetEncoder extends FataOpMode {
    @Override
    protected void onGoGoGo() {
        super.onGoGoGo();
        bally().resetEncoder();
    }
}
