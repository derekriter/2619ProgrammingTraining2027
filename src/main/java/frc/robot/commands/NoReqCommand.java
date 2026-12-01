package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;

public class NoReqCommand extends Command {
    
    /**
     * Does nothing. Returns an object of NoReqCommand.
     */
    public NoReqCommand() {}

    @Override
    public void initialize() {
        CommandScheduler.getInstance().schedule(new OtherCommand());
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public boolean runsWhenDisabled() {
        return false;
    }
}
