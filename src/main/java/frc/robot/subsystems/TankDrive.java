package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import frc.robot.commands.Drive;

public class TankDrive {

    private TalonSRX leftMotor;
    private TalonSRX rightMotor;
    public Drive driveSub;

    public TankDrive(){
    leftMotor = new TalonSRX(2);
    rightMotor = new TalonSRX(12);
    }

public void driveMotors(double joystickLeft, double joystickRight) {
        leftMotor.set(TalonSRXControlMode.PercentOutput, joystickLeft);
        rightMotor.setInverted(true);
        rightMotor.set(TalonSRXControlMode.PercentOutput, joystickRight);
}
}
