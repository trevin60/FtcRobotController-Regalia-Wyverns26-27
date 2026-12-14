package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

//import org.firstinspires.ftc.teamcode.Subsystems.Limelight;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Subsystems.RobotClass;
import org.firstinspires.ftc.teamcode.Subsystems.Tools;
import org.firstinspires.ftc.teamcode.Subsystems.alliances;

@TeleOp(name = "MecanumDrive", group = "TeleOp")
public class MecanumDrive extends LinearOpMode {


    RobotClass robot;
    Tools tools;

    @Override
    public void runOpMode() {
        robot = new RobotClass(hardwareMap);
        tools = new Tools(hardwareMap);
        double []wheelSpeeds = {0,0,0,0};
        // Driver 1 (Gamepad 1): Drivetrain

        telemetry.addData("Status", "Initialized. Gamepad1 = Chassis | Gamepad2 = Tools");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            // =========================================================
            // GAMEPAD 1 (DRIVER): Drivetrain & Chassis Control
            // =========================================================

            // Intake B=Intake X=Outtake
            if (gamepad1.b) {
                tools.intake.setPower(1.0);
            }
            if (gamepad1.x) {
                tools.intake.setPower(-1.0);
            } else {
                tools.intake.setPower(0);
            }

            // Flywheel Control: Button A = Auto Distance Velocity
            if (gamepad1.a) {
                //double distanceInches = limelight.getDistanceInches();
                //tools.flywheelPewByDistance(distanceInches);
                tools.flywheel.setPower(.60);
                tools.flywheel2.setPower(.60);
                tools.flywheel2.setPower(0);
            }
            // Right Trigger=Transfer
            if (gamepad1.left_trigger > 0) {
                tools.transfer.setPower(-0.8);
            } else {
                tools.transfer.setPower(0);
            }
            double strafe = -gamepad1.left_stick_x;
            double drive = gamepad1.left_stick_y; // Invert Y stick so forward is positive
            double turn = -gamepad1.right_stick_x;//reversee the motors later instead
            double robotHeading = robot.imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
            robot.driveNotFieldCentric(strafe, drive, turn);
        }
    }
}
