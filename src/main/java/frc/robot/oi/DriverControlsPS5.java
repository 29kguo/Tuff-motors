package frc.robot.oi;

import edu.wpi.first.wpilibj2.command.button.CommandPS5Controller;
import edu.wpi.first.wpilibj2.command.button.Trigger;

public class DriverControlsPS5 implements DriverControls {
    private CommandPS5Controller m_controller;

    public DriverControlsPS5(int port) {
        m_controller = new CommandPS5Controller(port);
    }

    @Override
    public Trigger leftForward() {
        return m_controller.L1();
    }

    @Override
    public Trigger rightForward() {
        return m_controller.R1();
    }

    @Override
    public Trigger leftBackwards() {
        return m_controller.L2();
    }

    @Override
    public Trigger rightBackwards() {
        return m_controller.R2();
    }

    @Override
    public Trigger stop() {
        return m_controller.cross();
    }

    @Override
    public Trigger setLeftPosition() {
        return m_controller.square();
    }

    @Override
    public Trigger setRightPosition() {
        return m_controller.circle();
    }
}
