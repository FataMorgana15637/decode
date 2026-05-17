package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action;//package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.action;//package org.firstinspires.ftc.teamcode.fataopmode.impl.robot.ballycarousel.action;
//
//import org.firstinspires.ftc.teamcode.fataopmode.impl.action.list.SequentialActionListRunner;
//import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselConstants;
//
//import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;
//
//public class BallyTransferAction extends SequentialActionListRunner {
//    BallyTransferAction() {
//        super(simply(() -> BallyActions.setTarget(BallyCarouselConstants.drumStartTransferPos))
//                .until(getBallyCarousel().isInPosition())
//                .then(BallyActions.setPower(BallyCarouselConstants.transferSpeed))
//                .also(BallyActions.setTransfer(BallyCarouselConstants.transferTransferSpeed))
//        );
//    }
//}
