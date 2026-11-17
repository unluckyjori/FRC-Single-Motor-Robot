// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.RelativeEncoder;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class Arm extends SubsystemBase {
  /** Creates a new rotate. */
  private final SparkMax motor;
  private final RelativeEncoder encoder;
  private final double gearRatio;

  // Makes new arm object
  public Arm(int canId, double gearRatio) {
    motor = new SparkMax(canId, MotorType.kBrushless);
    encoder = motor.getEncoder();
    this.gearRatio = gearRatio;
  }

  // Returns current angle
  public double getAngle() {
    return encoder.getPosition() * 360.0 / gearRatio;
  }

  public void setPower(double power) {
    motor.set(power);
  }
}
