package frc.robot.subsystems.MotorsA;

import org.littletonrobotics.junction.AutoLog;

public interface MotorsAIO {
  @AutoLog
  public static class motorsInputs {
    public boolean leftConnected;

    public double leftVelocityRPS;

    // public double leftStatorCurrent;

    // public double leftSupplyCurrent;

    public double leftVoltage;


    public double leftCurrentLimit;

    public int leftPosition;
  }

  public void updateInputs(motorsInputs inputs);

  public void setLeftVelocity(double leftVelocityRPS);

  public void setVoltage(double volts);

  public void setCurrentLimits(double supplyLimit);

  public void setPositionFinal(int leftPosition);

}
