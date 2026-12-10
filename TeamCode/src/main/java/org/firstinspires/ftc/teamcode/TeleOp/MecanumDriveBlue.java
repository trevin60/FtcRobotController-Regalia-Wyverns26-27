package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.Subsystems.alliances;

@TeleOp(name = "MecanumDriveBlue", group = "TeleOp")
public class MecanumDriveBlue extends MecanumDrive{
    public MecanumDriveBlue() {super(alliances.BLUE);}
}
