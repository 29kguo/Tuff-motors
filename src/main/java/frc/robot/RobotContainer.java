// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;

import frc.robot.oi.DriverControlsPS5;
import frc.robot.subsystems.MotorsIO;
import frc.robot.subsystems.MotorsIOKraken;


public class RobotContainer {
  private static DriverControlsPS5 m_controller;

  private static MotorsIO m_motorsIO;

  public RobotContainer() {
    configureControllers();
    configureSubsystems();
    configureBindings();
  }

  private void configureControllers() {
    m_controller = new DriverControlsPS5(3);
  }

  private void configureSubsystems() {
    m_motorsIO = new MotorsIOKraken(Constants.Ports.leftMotorPort, Constants.Ports.rightMotorPort, Constants.Bus.kDriveCanivore);
  }

  private void configureBindings() {
    m_controller
        .leftForward()
        .onTrue(
            Commands.runOnce(
                () -> {
                  m_motorsIO.setLeftVelocity(2);
                }));

    m_controller
        .rightForward()
        .onTrue(
            Commands.runOnce(
                () -> {
                  m_motorsIO.setRightVelocity( 2);
                }));

    m_controller
        .leftBackwards()
        .onTrue(
            Commands.runOnce(
                () -> {
                  m_motorsIO.setLeftVelocity(-2);
                }));

    m_controller
        .rightBackwards()
        .onTrue(
            Commands.runOnce(
                () -> {
                  m_motorsIO.setRightVelocity(-2);
                }));

    m_controller
                .stop().onTrue(
                  Commands.runOnce(
                    () -> {
                      m_motorsIO.setLeftVelocity(0);
                      m_motorsIO.setRightVelocity(0);
                    }
                  )
                );
  }


  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
