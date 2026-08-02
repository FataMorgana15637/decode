package org.firstinspires.ftc.teamcode.fataopmode.api.robot;

//import com.roboctopi.cuttlefishftcbridge.devices.CuttleRevHub;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.roboctopi.cuttlefishftcbridge.devices.CuttleRevHub;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.api.robot.hardware.Subsystem;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.LED.BlinlklinLEDDriver;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyCarouselSubsystem;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.drive.DriveSubsystem;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.intake.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.parking.ParkingSubsystem;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.vision.Lamlam;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuri.YuriSubsystem;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.yuriach.YuriachSubsystem;

import java.util.List;

public class FataRobot {
    private final Subsystem[] subsystems = {
//            DriveTerainSubsystem.drive(),
            DriveSubsystem.drive(),
            IntakeSubsystem.intake(),
            BallyCarouselSubsystem.bally(),
            YuriachSubsystem.yuriach(),
            YuriSubsystem.yuri(),
            Lamlam.lamlam(),
            ParkingSubsystem.parking(),
            BlinlklinLEDDriver.blinky()
    };

    private CuttleRevHub controlHub, expansionHub;
    private List<LynxModule> allHubs;

    public void init() {

        allHubs = FataMain.getCurrentOpMode().hardwareMap.getAll(LynxModule.class);

        controlHub = new CuttleRevHub(
                FataMain.getCurrentOpMode().hardwareMap,
                "Control Hub"
        );

        expansionHub = new CuttleRevHub(
                FataMain.getCurrentOpMode().hardwareMap,
                "Expansion Hub 2"
        );

        for (LynxModule hub : allHubs){
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        }


        for (Subsystem s : subsystems)
            if (s.isEnabled()) {
                s.hardwareInit();
            }

        for (Subsystem s : subsystems)
            if (s.isEnabled()) s.opModeInit();

    }
    public void update() {
        controlHub.pullBulkData();
        expansionHub.pullBulkData();

        for (Subsystem s : subsystems)
            if (s.isEnabled()) s.update();
    }


    public void stop() {
        for (Subsystem s : subsystems)
            if (s.isEnabled()) s.stop();

        controlHub = expansionHub = null;
    }

    public CuttleRevHub getControlHub() {
        return controlHub;
    }

    public CuttleRevHub getExpansionHub() {
        return expansionHub;
    }
}
