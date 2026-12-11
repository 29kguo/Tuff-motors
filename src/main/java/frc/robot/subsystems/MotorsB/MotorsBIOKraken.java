package frc.robot.subsystems.MotorsB;

import static edu.wpi.first.units.Units.RotationsPerSecond;
import static edu.wpi.first.units.Units.Volts;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.ConnectedMotorValue;

import edu.wpi.first.units.CurrentUnit;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Voltage;
import frc.robot.Constants;
import frc.robot.Constants.CurrentLimitConstants;

public class MotorsBIOKraken implements MotorsBIO {
  private TalonFX m_rightMotor;

  private TalonFXConfiguration m_config;
  private VelocityVoltage m_velocityControl = new VelocityVoltage(0).withEnableFOC(true);

  private StatusSignal<ConnectedMotorValue> m_rightConnected;

  private StatusSignal<Voltage> m_rightVoltage;

  private StatusSignal<AngularVelocity> m_rightVelocityRPS;

  private StatusSignal<CurrentUnit> m_rightCurrentLimit;

  // private StatusSignal<Current> m_rightSupplyCurrent;

  // private StatusSignal<Current> m_rightStatorCurrent;

  public MotorsBIOKraken(int right, CANBus bus) {
    m_rightMotor = new TalonFX(right, bus);

    var currentLimits = new CurrentLimitsConfigs()
        .withSupplyCurrentLimitEnable(true)
        .withSupplyCurrentLimit(CurrentLimitConstants.kMotorSupplyCurrentLimit)
        .withStatorCurrentLimitEnable(true)
        .withStatorCurrentLimit(CurrentLimitConstants.kMotorDefaultStatorCurrentLimit);

    m_config = new TalonFXConfiguration().withCurrentLimits(currentLimits);
  }

  @Override
  public void updateInputs(motorsBInputs inputs) {
    if (!Constants.kUseBaseRefreshManager) {
      BaseStatusSignal.refreshAll(
          m_rightVoltage,
          m_rightVelocityRPS,
          m_rightConnected,
          m_rightCurrentLimit,
          m_rightCurrentLimit
      // m_rightSupplyCurrent,
      //m_rightStatorCurrent
      );
    }

    m_rightConnected = m_rightMotor.getConnectedMotor();

    m_rightVoltage = m_rightMotor.getMotorVoltage();

    m_rightVelocityRPS = m_rightMotor.getVelocity();

    StatusSignal.setUpdateFrequencyForAll(
        50,
        m_rightConnected,
        m_rightVoltage,
        m_rightVelocityRPS);

    inputs.rightConnected = m_rightConnected.getValue() != ConnectedMotorValue.Unknown;
    inputs.rightVoltage = m_rightVoltage.getValue().in(Volts);
    inputs.rightVelocityRPS = m_rightVelocityRPS.getValue().in(RotationsPerSecond);
  }

  @Override
  public void setRightVelocity(double rightVelocityRPS) {
    m_rightMotor.setControl(m_velocityControl.withVelocity(rightVelocityRPS));
  };

  @Override
  public void setVoltage(double volts) {
    m_rightMotor.setVoltage(volts);

  };

  @Override
  public void setCurrentLimits(double supplyLimit) {
    m_rightMotor
        .getConfigurator()
        .apply(m_config.CurrentLimits.withSupplyCurrentLimit(supplyLimit), 0.0);
  };

  @Override
  public void setPositionFinal(int rightPosition) {
      m_rightMotor
      .setPosition(rightPosition);
  }
}
