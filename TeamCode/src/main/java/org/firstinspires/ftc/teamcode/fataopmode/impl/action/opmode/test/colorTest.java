package org.firstinspires.ftc.teamcode.fataopmode.impl.action.opmode.test;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.ColorRangeSensor;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import org.firstinspires.ftc.teamcode.fataopmode.FataMain;
import org.firstinspires.ftc.teamcode.fataopmode.impl.action.robot.ballycarousel.BallyConstants;

import static org.firstinspires.ftc.teamcode.fataopmode.impl.action.action.ActionFactory.simply;

@Configurable
@TeleOp
public class colorTest extends LinearOpMode {
    public static float gain = 60;
    private NormalizedColorSensor[] sensors;
    @Override
    public void runOpMode() throws InterruptedException {
        NormalizedColorSensor colorSensor =
                (NormalizedColorSensor) hardwareMap.colorSensor.get("colorSensor");
        NormalizedColorSensor secondery =
                (NormalizedColorSensor) hardwareMap.colorSensor.get("secondery");
        NormalizedColorSensor thirdery =
                (NormalizedColorSensor) hardwareMap.colorSensor.get("thirdery");

        colorSensor.setGain(gain);
        secondery.setGain(gain);
        thirdery.setGain(gain);
        sensors = new NormalizedColorSensor[] { colorSensor, secondery, thirdery};



        waitForStart();
        while (!isStopRequested()) {
            telemetry.addData("Zb", colorSensor.getNormalizedColors().blue);//colorSensor.getNormalizedColors().alpha);
            telemetry.addData("Zg", colorSensor.getNormalizedColors().green);//colorSensor.getNormalizedColors().alpha);
            telemetry.addData("Zr", colorSensor.getNormalizedColors().red);//colorSensor.getNormalizedColors().alpha);

            float greenZ = colorSensor.getNormalizedColors().green ;// colorSensor.getNormalizedColors().alpha;
            float blueZ = colorSensor.getNormalizedColors().blue ;// colorSensor.getNormalizedColors().alpha;
            float redZ = colorSensor.getNormalizedColors().red ;// colorSensor.getNormalizedColors().alpha;

            float greenO = secondery.getNormalizedColors().green ;// secondery.getNormalizedColors().alpha;
            float blueO = secondery.getNormalizedColors().blue ;// secondery.getNormalizedColors().alpha;
            float redO = secondery.getNormalizedColors().red ;// secondery.getNormalizedColors().alpha;

            float greenT = thirdery.getNormalizedColors().green ;// thirdery.getNormalizedColors().alpha;
            float blueT = thirdery.getNormalizedColors().blue ;// thirdery.getNormalizedColors().alpha;
            float redT = thirdery.getNormalizedColors().red ;/// thirdery.getNormalizedColors().alpha;

            float Zalpha = colorSensor.getNormalizedColors().alpha;
            float Oalpha = secondery.getNormalizedColors().alpha;
            float Talpha = thirdery.getNormalizedColors().alpha;

            telemetry.addData("secondery red", redT);
            telemetry.addData("secondery blue", blueT);
            telemetry.addData("secondr green", greenT);

            telemetry.addData("third red", redO);
            telemetry.addData("third blue", blueO);
            telemetry.addData("third green", greenO);

            telemetry.addData("alpha zero", colorSensor.getNormalizedColors().alpha);
            telemetry.addData("alpha one", secondery.getNormalizedColors().alpha);
            telemetry.addData("alpha two", thirdery.getNormalizedColors().alpha);



            telemetry.addData("Zero Green", blueZ > 0.08 && greenZ/redZ > 1.8 && Zalpha < 0.85);
            telemetry.addData("zeroPurple", blueZ > 0.08 && greenZ/redZ <= 1.8 && Zalpha < 0.85);
            telemetry.addData("one Green", blueO > 0.08 && greenO/redO > 1.8 && Oalpha  < 0.85);
            telemetry.addData("one purple",blueO > 0.08 && greenO/redO <= 1.8 && Oalpha  < 0.85);
            telemetry.addData("two Green", blueT > 0.08 && greenT/redT > 1.8 && Talpha < 0.85);
            telemetry.addData("two purple", blueT > 0.08 && greenT/redT <= 1.8 && Talpha < 0.85);

// green : red < 0.45 && green/red > 1.8
//  purple : red > 0.55 && green/red <= 1.8
            telemetry.update();
        }
    }
}
