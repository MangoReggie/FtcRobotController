package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class ConditionalStatements extends OpMode {
    @Override
    public void init() {

    }

    @Override
    public void loop() {
        boolean aButton = gamepad1.a;
        // true or false
        if (aButton) {
            telemetry.addData("A/X Button", "Pressed!");
        } else {
            telemetry.addData("A Button", "NOT Pressed");
        }

        telemetry.addData("A Button State:", aButton);

        double leftJoystickY = gamepad1.left_stick_y;

        if (leftJoystickY < 0) {
            telemetry.addData("Left Stick", "is Negative");
        }

        else if (leftJoystickY > 0.5) {
            telemetry.addData("Left Stick", "Greater than 50%");
        }

        else if (leftJoystickY > 0) {
            telemetry.addData("Left Stick", "is greater than 0");
        }

        else {
            telemetry.addData("Left Stick", "is Zero!");
        }

        telemetry.addData("Left Stick Value:", leftJoystickY);

    }

}

/*
If it is sunny AND > 30 degrees -> wear shorts

AND - && (leftJoystickY < 0.5 && leftJoystickY > 0)
OR - || (if 
NOT - !
 */
