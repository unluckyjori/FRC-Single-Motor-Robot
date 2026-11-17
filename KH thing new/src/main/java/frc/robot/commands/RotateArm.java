// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Arm;

public class RotateArm extends Command {
    private final Arm arm;
    private final double targetAngle;

    public RotateArm(Arm armCurrent, double targetDegrees) {
        arm = armCurrent;
        targetAngle = targetDegrees;
        addRequirements(arm);
    }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    double error = targetAngle - arm.getAngle();
    double power = MathUtil.clamp(error * 0.01, -0.2, 0.2);
    arm.setPower(power);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    arm.setPower(0.0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return Math.round(arm.getAngle()) == Math.round(targetAngle);
  }
}
