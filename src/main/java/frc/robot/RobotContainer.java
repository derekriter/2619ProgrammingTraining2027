package frc.robot;

import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.Command.InterruptionBehavior;
import edu.wpi.first.wpilibj2.command.button.CommandJoystick;
import frc.robot.commands.BothMotorDriveCommand;
import frc.robot.commands.LeftMotorDriveCommand;
import frc.robot.subsystems.TestSubsystem;

public class RobotContainer {
    
    private TestSubsystem testSubsystem;

    private CommandJoystick joystick1;

    public RobotContainer() {
        testSubsystem = new TestSubsystem();

        joystick1 = new CommandJoystick(0);

        configureBindings();
    }

    public void configureBindings() {
        joystick1.button(2).onTrue(new LeftMotorDriveCommand(testSubsystem, joystick1.getHID()));

        joystick1.button(1).onTrue(new BothMotorDriveCommand(testSubsystem, joystick1.getHID()));

        CommandScheduler.getInstance().schedule(new SequentialCommandGroup(
            new LeftMotorDriveCommand(testSubsystem, joystick1.getHID()),
            new BothMotorDriveCommand(testSubsystem, joystick1.getHID())
        ).withName("sdfnsjdkfsd"), new ParallelCommandGroup());

        
        new ParallelRaceGroup()

        Commands.sequence(new LeftMotorDriveCommand(testSubsystem, joystick1.getHID()), new BothMotorDriveCommand(testSubsystem, joystick1.getHID()));
        
    }
}
