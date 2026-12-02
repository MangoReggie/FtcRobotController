package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class GamePadPractice extends OpMode {
    @Override
    public void init() {
        // runs ONCE
    }

    @Override
    public void loop() {
        //runs 50x a second, constantly
        double speedForward = -gamepad1.left_stick_y / 2.0;

        telemetry.addData("x",gamepad1.left_stick_x);
        telemetry.addData("y",speedForward);
        telemetry.addData("A/X Button",gamepad1.a);
    }

    /*
    1. Add telemetry for the right joystick
    2. Add telemetry for the B/O button
    3. Add telemetry data to report the DIFFERENCE (Subtract) between X left joystick and X right joystick
    4. Add telemetry data to report the SUM (Add) of both rear triggers
     */
}
