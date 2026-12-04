package frc.robot.commands;

import static edu.wpi.first.units.Units.Percent;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystem.TankDriveSub;

public class TankDriveCommand extends Command {
    private TankDriveSub tank;
    private Joystick leftJoystick;
    private Joystick rightJoystick;
    
    public TankDriveCommand(Joystick joyleft,Joystick joyright,TankDriveSub _tank) {
        tank=_tank;
        leftJoystick=joyleft;
        rightJoystick=joyright;

    }
        
    @Override
    public void execute(){
        double left2=leftJoystick.getY();
        double right2=rightJoystick.getY();
        tank.makeMotorGo(left2, right2);
    }
    @Override
    public void end(boolean interrupted) {
        tank.makeMotorGo(0, 0);
    }

    @Override
    public boolean isFinished(){
        return false;
    }
}
