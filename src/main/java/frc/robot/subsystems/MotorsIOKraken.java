package frc.robot.subsystems;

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

public class MotorsIOKraken implements MotorsIO {
  private TalonFX m_leftMotor;
  private TalonFX m_rightMotor;

  private TalonFXConfiguration m_config;
  private VelocityVoltage m_velocityControl = new VelocityVoltage(0).withEnableFOC(true);

  private StatusSignal<ConnectedMotorValue> m_leftConnected;
  private StatusSignal<ConnectedMotorValue> m_rightConnected;

  private StatusSignal<Voltage> m_leftVoltage;
  private StatusSignal<Voltage> m_rightVoltage;

  private StatusSignal<AngularVelocity> m_leftVelocityRPS;
  private StatusSignal<AngularVelocity> m_rightVelocityRPS;

  private StatusSignal<CurrentUnit> m_leftCurrentLimit;
  private StatusSignal<CurrentUnit> m_rightCurrentLimit;

  // private StatusSignal<Current> m_leftSupplyCurrent;
  // private StatusSignal<Current> m_rightSupplyCurrent;

  // private StatusSignal<Current> m_leftStatorCurrent;
  // private StatusSignal<Current> m_rightStatorCurrent;

  public MotorsIOKraken(int left, int right, CANBus bus) {
    m_leftMotor = new TalonFX(left, bus);
    m_rightMotor = new TalonFX(right, bus);

    var currentLimits = new CurrentLimitsConfigs()
        .withSupplyCurrentLimitEnable(true)
        .withSupplyCurrentLimit(CurrentLimitConstants.kMotorSupplyCurrentLimit)
        .withStatorCurrentLimitEnable(true)
        .withStatorCurrentLimit(CurrentLimitConstants.kMotorDefaultStatorCurrentLimit);

    m_config = new TalonFXConfiguration().withCurrentLimits(currentLimits);
  }

  @Override
  public void updateInputs(motorsInputs inputs) {
    if (!Constants.kUseBaseRefreshManager) {
      BaseStatusSignal.refreshAll(
          m_leftVoltage, m_rightVoltage,
          m_leftVelocityRPS, m_rightVelocityRPS,
          m_leftConnected, m_rightConnected,
          m_leftCurrentLimit, m_rightCurrentLimit,
          m_leftCurrentLimit, m_rightCurrentLimit
      // m_leftSupplyCurrent, m_rightSupplyCurrent,
      // m_leftStatorCurrent, m_rightStatorCurrent
      );
    }

    m_leftConnected = m_leftMotor.getConnectedMotor();
    m_rightConnected = m_rightMotor.getConnectedMotor();

    m_leftVoltage = m_leftMotor.getMotorVoltage();
    m_rightVoltage = m_rightMotor.getMotorVoltage();

    m_leftVelocityRPS = m_leftMotor.getVelocity();
    m_rightVelocityRPS = m_rightMotor.getVelocity();

    StatusSignal.setUpdateFrequencyForAll(
        50,
        m_leftConnected,
        m_rightConnected,
        m_leftVoltage,
        m_rightVoltage,
        m_leftVelocityRPS,
        m_rightVelocityRPS);

    inputs.leftConnected = m_leftConnected.getValue() != ConnectedMotorValue.Unknown;
    inputs.leftVoltage = m_leftVoltage.getValue().in(Volts);
    inputs.leftVelocityRPS = m_leftVelocityRPS.getValue().in(RotationsPerSecond);

    inputs.rightConnected = m_rightConnected.getValue() != ConnectedMotorValue.Unknown;
    inputs.rightVoltage = m_rightVoltage.getValue().in(Volts);
    inputs.rightVelocityRPS = m_rightVelocityRPS.getValue().in(RotationsPerSecond);
  }

  @Override
  public void setLeftVelocity(double leftVelocityRPS) {
    m_leftMotor.setControl(m_velocityControl.withVelocity(leftVelocityRPS));
  };

  @Override
  public void setRightVelocity(double rightVelocityRPS) {
    m_rightMotor.setControl(m_velocityControl.withVelocity(rightVelocityRPS));
  };

  @Override
  public void setVoltage(double volts) {
    m_leftMotor.setVoltage(volts);
    m_rightMotor.setVoltage(volts);

  };

  @Override
  public void setCurrentLimits(double supplyLimit) {
    m_leftMotor
        .getConfigurator()
        .apply(m_config.CurrentLimits.withSupplyCurrentLimit(supplyLimit), 0.0);
    m_rightMotor
        .getConfigurator()
        .apply(m_config.CurrentLimits.withSupplyCurrentLimit(supplyLimit), 0.0);
  };

}
