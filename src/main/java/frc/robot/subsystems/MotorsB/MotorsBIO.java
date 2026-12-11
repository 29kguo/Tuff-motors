package frc.robot.subsystems.MotorsB;

import org.littletonrobotics.junction.AutoLog;

public interface MotorsBIO {
  @AutoLog
  public static class motorsBInputs {
    public boolean rightConnected;

    public double rightVelocityRPS;

    // public double rightStatorCurrent;

    // public double rightSupplyCurrent;

    public double rightVoltage;

    public double rightCurrentLimit;

    public int rightPosition;

  }

  public void updateInputs(motorsBInputs inputs);

  public void setRightVelocity(double rightVelocityRPS);

  public void setVoltage(double volts);

  public void setCurrentLimits(double supplyLimit);

  public void setPositionFinal(int rightPosition);

}
