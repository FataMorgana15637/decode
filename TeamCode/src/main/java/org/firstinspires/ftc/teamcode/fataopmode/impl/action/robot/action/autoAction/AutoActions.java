package org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.action.autoAction;

import org.firstinspires.ftc.teamcode.fataopmode.api.action.Action;

public class AutoActions {
    public static Action intake() {
        return new AutoIntakeTransfetAction();
    }

    public static Action yuri() {
        return new AutoYuriTransferAction();
    }

    public static Action yuri(boolean[] ga) {
        return new AutoYuriTransferAction(ga);
    }

}
