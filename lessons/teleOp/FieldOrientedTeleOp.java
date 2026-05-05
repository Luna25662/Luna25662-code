package org.firstinspires.ftc.teamcode.lessons.teleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Hardware.IMU_HW;

@TeleOp
public class FieldOrientedTeleOp extends OpMode {
    ChassisHardware chassis = new ChassisHardware();
    @Override
    public void init(){
     chassis.init(hardwareMap);

    }
    @Override
    public void loop(){




        // 1. Get joystick inputs
        double y = -gamepad1.left_stick_y; // Remember, Y stick is reversed
        double x = gamepad1.left_stick_x;
        double rx = gamepad1.right_stick_x;

        // 2. Get the robot heading from the IMU
        double botHeading = chassis.imu.getHeading(AngleUnit.RADIANS);

        // 3. Rotate the movement vector by the robot's heading
        // This math "tricks" the robot into thinking its front is facing the field's front
        double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
        double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);


        chassis.upperLeft.setPower
                (y -x -rx);
        chassis.upperRight.setPower
                (y + x + rx);
        chassis.lowerLeft.setPower
                (y + x - rx);
        chassis.lowerRight.setPower
                (y - x + rx);



    }
    }

