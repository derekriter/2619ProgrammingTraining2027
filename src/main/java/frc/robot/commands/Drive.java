package frc.robot.commands;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.TankDrive;

public class Drive extends Command { 
    private Joystick leftJoy;
    private Joystick rightJoy;
    private TankDrive drive;
    
    public Drive(Joystick joystickLeft, Joystick joystickRight, TankDrive driveSub) {
    leftJoy = joystickLeft;
    rightJoy = joystickRight;
    drive = driveSub;
    }

    @Override
    public void execute() {
        double leftY = leftJoy.getY();
        double rightY = rightJoy.getY();
        drive.driveMotors(leftY, rightY);
    }

    @Override
    public void end(boolean interrupted) {
        
    }
}


