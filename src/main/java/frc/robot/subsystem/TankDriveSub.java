package frc.robot.subsystem;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj.Joystick;

public class TankDriveSub {
    public TalonSRX motorright;
    public TalonSRX motorleft;
    public TankDriveSub(){
        motorleft=new TalonSRX(2);
        motorright=new TalonSRX(12);
        
    }
    public void makeMotorGo(double left, double right){
        motorleft.set(TalonSRXControlMode.PercentOutput, left);
        motorright.set(TalonSRXControlMode.PercentOutput, right);
    }
}
