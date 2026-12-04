package frc.robot;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.commands.TankDriveCommand;
import frc.robot.subsystem.TankDriveSub;

public class RobotContainer {
    private final Joystick joyright;
    private final Joystick joyleft;
    private final TankDriveSub tank;
    public RobotContainer(){
        joyright=new Joystick(1);
        joyleft=new Joystick(0); 
        tank=new TankDriveSub();
        
        new Trigger(() -> joyleft.getRawButton(2)).onTrue(new TankDriveCommand(joyleft, joyright, tank));
    }
}
