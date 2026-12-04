package frc.robot;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.commands.Drive;
import frc.robot.subsystems.TankDrive;

public class RobotContainer {
    private final Joystick joystickLeft;
    private final Joystick joystickRight;
    private final TankDrive driveSub;
    private final Drive driveCommand;

    public RobotContainer() {
        joystickLeft = new Joystick(1);
        joystickRight = new Joystick(0);
        driveSub = new TankDrive();
        driveCommand = new Drive(joystickLeft, joystickRight, driveSub);
        Trigger tankDriveTrigger = new Trigger(() -> joystickRight.getRawButtonPressed(2));
        tankDriveTrigger.onTrue(driveCommand);
    }
}
