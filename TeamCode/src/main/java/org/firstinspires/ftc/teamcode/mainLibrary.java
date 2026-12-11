package org.firstinspires.ftc.teamcode;


import com.qualcomm.hardware.rev.Rev2mDistanceSensor;
import com.qualcomm.hardware.rev.Rev9AxisImu;
import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.TouchSensor;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;


public class mainLibrary {
    //This class will act as our "goldfish" or "robot" class for the year
    public HardwareMap hwMap;

    public LinearOpMode auton;
    public double ElapsedTime;

    public enum Drivetrain {

        TANK

    }

    public Drivetrain drive;

    public Telemetry telemetry;

    //defines motors to all classes that call main/mainlibrary

    public DcMotorEx motorL, motorR, armMotor;

    public static DcMotorEx[] allMotors;

    public Servo rgbIndicator;

    public RevColorSensorV3 colorSensor;

    public TouchSensor touchSensor;

    public Rev2mDistanceSensor distanceSensor;

    public WebcamName camera;

    public IMU imu;

    //for commit

    public Rev9AxisImu ohMyCog;

    public boolean leftToggleToggle = true;


    public mainLibrary(OpMode opMode, Drivetrain drive) {

        this.hwMap = opMode.hardwareMap;

        this.drive = drive;

        this.telemetry = opMode.telemetry;

        setUpHardware();
    }

    public mainLibrary(LinearOpMode opMode, Drivetrain type) {

        this.auton = opMode;

        hwMap = opMode.hardwareMap;

        telemetry = opMode.telemetry;

        drive = type;

        setUpHardware();
    }

    public void setUpHardware() {
        switch (drive) {
            case TANK:
                //motors gotted in hardware map

                motorL = (DcMotorEx) hwMap.dcMotor.get("MotorL");
                motorR = (DcMotorEx) hwMap.dcMotor.get("MotorR");
                armMotor = (DcMotorEx) hwMap.dcMotor.get("armMotor");

                //all motors defined here

                allMotors = new DcMotorEx[]{motorL, motorR, armMotor};

                break;
        }

    }
}
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

//IB = Itty Bitty

public class IttyBittyJohnnyBot {

    LinearOpMode IBAuton;
    OpMode IBTeleop;

    private HardwareMap IBHwMap;
    public enum Drivetrain {SLOW,FAST}
    private Drivetrain drive;
    public DcMotor FL, BR;

    public void setupHardware() {
        switch (drive) {
            case SLOW:
                FL = IBHwMap.dcMotor.get("MotorFL");
                BR = IBHwMap.dcMotor.get("MotorBR");
                BR.setDirection(DcMotorSimple.Direction.REVERSE);
                break;

            case FAST:
                FL = IBHwMap.dcMotor.get("MotorFL");
                BR = IBHwMap.dcMotor.get("MotorBR");
                BR.setDirection(DcMotorSimple.Direction.REVERSE);
                break;
        }
    }

    public IttyBittyJohnnyBot(OpMode opmode, Drivetrain drivetrain){
        this.IBTeleop = opmode;
        this.IBHwMap = opmode.hardwareMap;
        this.drive = drivetrain;
        setupHardware();
    }

    public void move(double y, double turn){
        double denom;
        double FLPower;
        double BRPower;
        switch (drive) {
            case FAST:
                denom = Math.max(Math.abs(y) + Math.abs(turn), 1);
                FLPower = (y + turn) / denom;
                BRPower = (y - turn) / denom;
                FL.setPower(FLPower);
                BR.setPower(BRPower);
                break;
            case SLOW:
                denom = Math.max(Math.abs(y) + Math.abs(turn), 1);
                FLPower = (y + turn) / denom;
                BRPower = (y - turn) / denom;
                FL.setPower(FLPower);
                BR.setPower(BRPower);
                break;
        }
    }

}

