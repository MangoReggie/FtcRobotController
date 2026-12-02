package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class VarPractice extends OpMode {
    @Override
    public void init() {
        int teamNumber = 785;
        double motorSpeed = 0.75;
        boolean clawClosed = true;
        String name = "Lucas";

        telemetry.addData("Team Number:", teamNumber);
        telemetry.addData("Motor Speed:", motorSpeed);
        telemetry.addData("Claw Closed?:", clawClosed);
        telemetry.addData("Name:", name);
    }

    @Override
    public void loop() {

    }
}

/*
    // data types
    int robotHeight; // Simple number: 25.5
    double motorSpeed; // Long number: 2.3889804983
    boolean clawClosed; // true or false

    robotHeight = 10;
    motorSpeed = 0.5;
    clawClosed = true;
}

 */

/*
1. Change the String variable "name" to our team name "Pathfinder Tech Robotics"
 */