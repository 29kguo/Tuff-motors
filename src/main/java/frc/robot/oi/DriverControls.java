package frc.robot.oi;

import edu.wpi.first.wpilibj2.command.button.Trigger;

public interface DriverControls {

  public Trigger leftForward();

  public Trigger rightForward();

  public Trigger leftBackwards();

  public Trigger rightBackwards();

  public Trigger stop();

  public Trigger setLeftPosition();

  public Trigger setRightPosition();
}