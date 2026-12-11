package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

public class movementClasses {

    public mainLibrary mainLibrary;

    public double tickPerInch = 50;

    public driverCentricMovement driverCentricMovement;

    public movementClasses(mainLibrary mainLibrary, driverCentricMovement driverCentricMovement) {

        this.mainLibrary = mainLibrary;

        this.driverCentricMovement = driverCentricMovement;

    }
}

