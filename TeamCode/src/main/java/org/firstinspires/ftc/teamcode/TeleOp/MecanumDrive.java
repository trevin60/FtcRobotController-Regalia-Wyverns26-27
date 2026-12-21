package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Subsystems.RobotClass;
import org.firstinspires.ftc.teamcode.Subsystems.Tools;

@TeleOp(name = "MecanumDrive", group = "TeleOp")
@SuppressWarnings("unused")
public class MecanumDrive extends LinearOpMode {


    RobotClass robot;
    Tools tools;

    @Override
    public void runOpMode() {
        robot = new RobotClass(hardwareMap);
        tools = new Tools(hardwareMap);
        // Driver 1 (Gamepad 1): Drivetrain

        telemetry.addData("Status", "Initialized. Gamepad1 = Chassis | Gamepad2 = Tools");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {

            // GAMEPAD 1 (DRIVER): Drivetrain & Chassis Control

            double strafe = -gamepad1.left_stick_x;
            double drive = gamepad1.left_stick_y; // Invert Y stick so forward is positive
            double turn = -gamepad1.right_stick_x;//reverse the motors later instead
            double robotHeading = robot.imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
            robot.driveNotFieldCentric(strafe, drive, turn);

            // GAMEPAD 2 (TOOL): Subsystem Control

            // Intake B=Intake X=Outtake

            if (gamepad2.b) {
                tools.intake.setPower(-1.0);
                if (gamepad2.x) {
                    tools.intake.setPower(1.0);
                } else {
                    tools.intake.setPower(0);
                }

                if (gamepad2.x) {
                    tools.intake.setPower(1.0);

                    if (gamepad2.a) {
                        //double distanceInches = limelight.getDistanceInches();
                        //tools.flywheelPewByDistance(distanceInches);
                        tools.flywheel.setPower(.50);
                        tools.flywheel2.setPower(-.50);
                    } else {
                        tools.flywheel.setPower(0);
                        tools.flywheel2.setPower(0);
                    }
                    // Flywheel Control: Button A = Auto Distance Velocity
                    // Right Trigger=Transfer
                    if (gamepad2.left_trigger > 0) {
                        tools.transfer.setPower(-0.8);
                    } else {
                        tools.transfer.setPower(0);
                    }
                }
            }
        }
    }
}