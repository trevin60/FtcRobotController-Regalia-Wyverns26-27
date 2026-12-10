package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.Subsystems.alliances;

@TeleOp(name = "MecanumDriveRed", group = "TeleOp")
public class MecanumDriveRed extends MecanumDrive{
    public MecanumDriveRed() {super(alliances.RED);}
}
