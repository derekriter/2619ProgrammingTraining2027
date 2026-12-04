package frc.robot;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.commands.DriveCommand;
import frc.robot.subsystems.DriveSub;

public class RobotContainer {
    private final Joystick joystickL;
    private final Joystick joystickR;
    private final DriveSub drive;
    private final DriveCommand command;
    
    public RobotContainer() {
        joystickL = new Joystick(1);
        joystickR = new Joystick(0);
        drive = new DriveSub();
        command = new DriveCommand(joystickL, joystickR, drive);
        Trigger driveTrigger = new Trigger(() -> joystickL.getRawButtonPressed(2));
        driveTrigger.onTrue(command);
    }
}