package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Limelight;
import org.firstinspires.ftc.teamcode.Subsystems.RobotClass;
import org.firstinspires.ftc.teamcode.Subsystems.Tools;
import org.firstinspires.ftc.teamcode.Subsystems.alliances;
public class MecanumDrive extends LinearOpMode {

    public MecanumDrive(alliances alliances) {
    }

    @Override
    public void runOpMode() throws InterruptedException {
        // Driver 1 (Gamepad 1): Drivetrain
        // Driver 2 (Gamepad 2): Subsystems / Tools
        RobotClass robot = new RobotClass(hardwareMap);
        Tools tools = new Tools(hardwareMap);
        Limelight limelight = new Limelight(hardwareMap);

        telemetry.addData("Status", "Initialized. Gamepad1 = Chassis | Gamepad2 = Tools");
        telemetry.update();

        waitForStart();

        try {
            while (opModeIsActive()) {
                // =========================================================
                // GAMEPAD 1 (DRIVER): Drivetrain & Chassis Control
                // =========================================================
                double strafe = gamepad1.left_stick_x;
                double drive = -gamepad1.left_stick_y; // Invert Y stick so forward is positive
                double turn = gamepad1.right_stick_x;

                // Reset field-centric orientation when Options or Back button is pressed on gamepad1
                if (gamepad1.options || gamepad1.back) {
                    robot.resetYaw();
                    gamepad1.rumble(200);
                }

                // Field-centric mecanum drive
                robot.driveFieldCentric(strafe, drive, turn);

                // =========================================================
                // GAMEPAD 2 (OPERATOR): Subsystems & Tools Control
                // =========================================================

                // Intake B=Intake X=Outtake
                if (gamepad2.b)
                    tools.intake.setPower(1.0);
                else if (gamepad2.x)
                    tools.intake.setPower(-1.0);
                else {
                    tools.intake.setPower(0);

                    // Flywheel Control: Button A = Auto Distance Velocity
                    if (gamepad2.a) {
                        double distanceInches = limelight.getDistanceInches();
                        tools.flywheelPewByDistance(distanceInches);
                    } else
                        tools.flywheel.setPower(0.5);
                    tools.flywheel2.setPower(-0.5);
                }
                // Right Trigger=Transfer
                if (gamepad2.right_trigger > 0.25) {
                    tools.transfer.setPower(0.8);
                }
                // Display Telemetry
                telemetry.addData("Heading (deg)", "%.1f", robot.getHeading());
                limelight.updateTelemetry(telemetry);
                telemetry.update();
                limelight.stop();
            }
        } finally {

        }
    }
}