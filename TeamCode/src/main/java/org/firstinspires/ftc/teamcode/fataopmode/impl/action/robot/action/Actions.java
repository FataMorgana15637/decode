package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action;

import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.simple.LazyAction;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.enums.BallyColour;
//import org.firstinspires.ftc.teamcode.fataopmode.impl.robot.ballycarousel.action.BallyTransferAction;

public class Actions {
    public static Action intakeTransferAction() {
        return new IntakeTransferRealAction();
    }

    public static Action intakeTransferActionCheck() {
        return null; // TODO
    }

    public static Action yuriTransferAction() {
        return new LazyAction(() -> new YuriTransferAction());
    }

    public static Action yuriTransferAction(boolean[] robotColor) {
        return new YuriTransferWithPattern(robotColor);
    }

    public static Action helper(BallyColour ballyColour) {
        return new  YuriTransferHelperAction(ballyColour);
    }

    public static Action accureate(BallyColour ballyColour) {
        return new YuriTransferAccureateAction(ballyColour);
    }

    public static Action yuriTransferAccurateAction(){
        return new LazyAction(() -> new yuriAccurate());
    }

    public static Action stoppppp() {
        return new StopppppAction();
    }
}
