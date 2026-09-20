// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;

import frc.robot.oi.DriverControlsPS5;
import frc.robot.subsystems.MotorsA.MotorsAIO;
import frc.robot.subsystems.MotorsA.MotorsAIOKraken;
import frc.robot.subsystems.MotorsB.MotorsBIO;
import frc.robot.subsystems.MotorsB.MotorsBIOKraken;

public class RobotContainer {
  private static DriverControlsPS5 m_controller;

  private static MotorsAIO m_motorsAIO;
  private static MotorsBIO m_motorsBIO;

  public RobotContainer() {
    configureControllers();
    configureSubsystems();
    configureBindings();
  }

  private void configureControllers() {
    m_controller = new DriverControlsPS5(3);
  }

  private void configureSubsystems() {
    m_motorsAIO = new MotorsAIOKraken(Constants.Ports.leftMotorPort, Constants.Bus.kDriveCanivore);
    m_motorsBIO = new MotorsBIOKraken(Constants.Ports.rightMotorPort, Constants.Bus.kDriveCanivore);
  }

  private void configureBindings() {
    m_controller
        .leftForward()
        .onTrue(
            Commands.runOnce(
                () -> {
                  m_motorsAIO.setLeftVelocity(2);
                }));

    m_controller
        .rightForward()
        .onTrue(
            Commands.runOnce(
                () -> {
                  m_motorsBIO.setRightVelocity(2);
                }));

    m_controller
        .leftBackwards()
        .onTrue(
            Commands.runOnce(
                () -> {
                  m_motorsAIO.setLeftVelocity(-2);
                }));

    m_controller
        .rightBackwards()
        .onTrue(
            Commands.runOnce(
                () -> {
                  m_motorsBIO.setRightVelocity(-2);
                }));

    // m_controller
    //     .stop().onTrue(
    //         Commands.runOnce(
    //             () -> {
    //               m_motorsAIO.setLeftVelocity(0);
    //               m_motorsBIO.setRightVelocity(0);
    //             }));

    m_controller
        .setLeftPosition().onTrue(
            Commands.runOnce(
                () -> {
                  m_motorsAIO.setPositionFinal(Constants.Position.leftPosition);
                }));

    m_controller
        .setRightPosition().onTrue(
            Commands.runOnce(
                () -> {
                  m_motorsBIO.setPositionFinal(Constants.Position.rightPosition);
                }));
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
