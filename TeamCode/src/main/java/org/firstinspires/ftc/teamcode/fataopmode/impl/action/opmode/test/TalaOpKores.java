package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.AllianceColor;
import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriConstants;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.actions.YuriActions;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.GamepadFactory.button;
import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem.drive;

//@TeleOp
public class TalaOpKores extends LinearOpMode {

        boolean autoDrive = false;

        @Override
        public void runOpMode() throws InterruptedException {
            waitForStart();


            while (!isStopRequested()) {
                if (!autoDrive) {
                        drive().setTeleOpDrive(
                                gamepad1.left_stick_y / (gamepad1.right_trigger > 0.3 ? 4.5 : 1),
                                gamepad1.left_stick_x / (gamepad1.right_trigger > 0.3 ? 4.5 : 1),
                                -gamepad1.right_stick_x / (gamepad1.right_trigger > 0.3 ? 4.5 : 1),
                                false
                        );
                    } else {
                        drive().setTeleOpDrive(
                                -gamepad1.left_stick_y / (gamepad1.right_trigger > 0.3 ? 4.5 : 1),
                                -gamepad1.left_stick_x / (gamepad1.right_trigger > 0.3 ? 4.5 : 1),
                                -gamepad1.right_stick_x / (gamepad1.right_trigger > 0.3 ? 4.5 : 1),
                                false
                        );
                    }
                    FataMain.drawCurrent();
            }
        }
}