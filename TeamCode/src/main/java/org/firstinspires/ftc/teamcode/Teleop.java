package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class Teleop extends OpMode {

    public driverCentricMovement driverCentricMovement;

    public mainLibrary mainLibrary;

    double ploopX;
    double ploopY;
    boolean leftToggleToggle;

    public void init() {
        mainLibrary = new mainLibrary(this, org.firstinspires.ftc.teamcode.mainLibrary.Drivetrain.TANK);
        driverCentricMovement = new driverCentricMovement(mainLibrary);
    }

    public void loop() {
        //loop or smth

        ploopX = gamepad1.left_stick_x;
        ploopY = gamepad1.left_stick_y;

        driverCentricMovement.driverMovement(ploopX, ploopY);

    if (gamepad1.right_trigger > .1) {

        mainLibrary.armMotor.setPower(0.5);

    } else if (gamepad1.left_trigger > .1) {

        mainLibrary.armMotor.setPower(-0.5);

    } else {

        mainLibrary.armMotor.setPower(0);

    }

    }
}                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           //god bless billy dignam + lakeman <3
