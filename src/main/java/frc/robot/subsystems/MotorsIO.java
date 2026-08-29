package frc.robot.subsystems;

import org.littletonrobotics.junction.AutoLog;

public interface MotorsIO {
  @AutoLog
  public static class motorsInputs {
    public boolean leftConnected;
    public boolean rightConnected;

    public double leftVelocityRPS;
    public double rightVelocityRPS;

    // public double leftStatorCurrent;
    // public double rightStatorCurrent;

    // public double leftSupplyCurrent;
    // public double rightSupplyCurrent;

    public double leftVoltage;
    public double rightVoltage;

    public double leftCurrentLimit;
    public double rightCurrentLimit;
  }

  public void updateInputs(motorsInputs inputs);

  public void setLeftVelocity(double leftVelocityRPS);

  public void setRightVelocity(double rightVelocityRPS);

  public void setVoltage(double volts);

  public void setCurrentLimits(double supplyLimit);

}
