package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;//package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;
//
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
//import org.firstinspires.ftc.teamcode.fataopmode.api.opmode.FataOpMode;
//
//import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
//import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.GamepadFactory.button;
////import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.Lamlam.lamlam;
//
//@TeleOp
//public class limelightTest extends FataOpMode {
//    @Override
//    protected void onInit(){
//
//    }
//    @Override
//    protected void onGoGoGo(){
//        button(() -> gamepad1.circle).whenPressed(() -> simply(() ->
//                lamlam().changePipeline(0)))
//                .create().schedule();
//
//        button(() -> gamepad1.cross).whenPressed(() -> simply(() ->
//                lamlam()
//                        .changePipeline(lamlam()
//                                .getAllianceColorPipeline())))
//                .create().schedule();
//
//        button(() -> gamepad1.triangle).whenPressed(() ->
//                simply(() ->
//                        lamlam().changePipeline(6)))
//                .create().schedule();
//    }
//}
