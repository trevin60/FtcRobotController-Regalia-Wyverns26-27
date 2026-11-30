package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Tools {
    public DcMotorEx intake, flywheel, transfer;

    // Motor encoder counts per revolution (Adjust for your flywheel motor, e.g., 28.0 for REV HD Hex / bare 6000 RPM motor)
    public static final double FLYWHEEL_CPR = 28.0;

    // Calibration table: Distance from AprilTag (inches) -> Target RPM
    private static final double[] FLYWHEEL_DISTANCE_INCHES = {12.0, 24.0, 36.0, 48.0, 60.0, 72.0};
    private static final double[] FLYWHEEL_TARGET_RPM = {1500.0, 2200.0, 2800.0, 3400.0, 4000.0, 4500.0};

    public Tools(HardwareMap hardwareMap) {
        transfer = hardwareMap.get(DcMotorEx.class, "transfer");
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
    }

    /**
     * Converts RPM to FTC DcMotorEx Velocity (encoder ticks per second).
     *
     * Formula: Ticks/Sec = (RPM * CPR) / 60
     */
    public double rpmToTicksPerSecond(double rpm) {
        return (rpm * FLYWHEEL_CPR) / 60.0;
    }

    /**
     * Converts camera-to-AprilTag distance (inches) into target flywheel RPM using linear interpolation.
     */
    public double getFlywheelRpmForDistance(double distanceInches) {
        if (!Double.isFinite(distanceInches) || distanceInches <= 0.0) {
            return Double.NaN;
        }

        if (distanceInches <= FLYWHEEL_DISTANCE_INCHES[0]) {
            return FLYWHEEL_TARGET_RPM[0];
        }

        int lastIndex = FLYWHEEL_DISTANCE_INCHES.length - 1;
        if (distanceInches >= FLYWHEEL_DISTANCE_INCHES[lastIndex]) {
            return FLYWHEEL_TARGET_RPM[lastIndex];
        }

        for (int i = 0; i < lastIndex; i++) {
            double lowerDistance = FLYWHEEL_DISTANCE_INCHES[i];
            double upperDistance = FLYWHEEL_DISTANCE_INCHES[i + 1];
            if (distanceInches <= upperDistance) {
                double fraction = (distanceInches - lowerDistance) / (upperDistance - lowerDistance);
                return FLYWHEEL_TARGET_RPM[i] + fraction * (FLYWHEEL_TARGET_RPM[i + 1] - FLYWHEEL_TARGET_RPM[i]);
            }
        }

        return Double.NaN;
    }
     //Sets the flywheel motor velocity in ticks/sec for a given distance in inches.

    public void flywheelPewByDistance(double distanceInches) {
        double targetRpm = getFlywheelRpmForDistance(distanceInches);
        if (Double.isFinite(targetRpm)) {
            double ticksPerSecond = rpmToTicksPerSecond(targetRpm);
            flywheel.setVelocity(ticksPerSecond);
        } else {
            flywheel.setVelocity(0);
        }
    }
     //Sets the flywheel motor velocity directly in RPM.

    public void setFlywheelRpm(double targetRpm) {
        double ticksPerSecond = rpmToTicksPerSecond(targetRpm);
        flywheel.setVelocity(ticksPerSecond);
    }
     //Stops the flywheel motor.

    public void stopFlywheel() {
        flywheel.setVelocity(0);
    }
}
