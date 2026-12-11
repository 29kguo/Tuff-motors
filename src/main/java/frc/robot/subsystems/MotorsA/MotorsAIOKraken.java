package frc.robot.subsystems.MotorsA;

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

public class MotorsAIOKraken implements MotorsAIO {
  private TalonFX m_leftMotor;

  private TalonFXConfiguration m_config;
  private VelocityVoltage m_velocityControl = new VelocityVoltage(0).withEnableFOC(true);

  private StatusSignal<ConnectedMotorValue> m_leftConnected;

  private StatusSignal<Voltage> m_leftVoltage;

  private StatusSignal<AngularVelocity> m_leftVelocityRPS;

  private StatusSignal<CurrentUnit> m_leftCurrentLimit;

  // private StatusSignal<Current> m_leftSupplyCurrent;

  // private StatusSignal<Current> m_leftStatorCurrent;

  public MotorsAIOKraken(int left, CANBus bus) {
    m_leftMotor = new TalonFX(left, bus);

    var currentLimits = new CurrentLimitsConfigs()
        .withSupplyCurrentLimitEnable(true)
        .withSupplyCurrentLimit(CurrentLimitConstants.kMotorSupplyCurrentLimit)
        .withStatorCurrentLimitEnable(true)
        .withStatorCurrentLimit(CurrentLimitConstants.kMotorDefaultStatorCurrentLimit);

    m_config = new TalonFXConfiguration().withCurrentLimits(currentLimits);
  }

  @Override
  public void updateInputs(MotorsInputs inputs) {
    if (!Constants.kUseBaseRefreshManager) {
      BaseStatusSignal.refreshAll(
          m_leftVoltage,
          m_leftVelocityRPS,
          m_leftConnected,
          m_leftCurrentLimit,
          m_leftCurrentLimit
      // m_leftSupplyCurrent,
      // m_leftStatorCurrent
      );
    }

    m_leftConnected = m_leftMotor.getConnectedMotor();

    m_leftVoltage = m_leftMotor.getMotorVoltage();

    m_leftVelocityRPS = m_leftMotor.getVelocity();

    StatusSignal.setUpdateFrequencyForAll(
        50,
        m_leftConnected,
        m_leftVoltage,
        m_leftVelocityRPS);

    inputs.leftConnected = m_leftConnected.getValue() != ConnectedMotorValue.Unknown;
    inputs.leftVoltage = m_leftVoltage.getValue().in(Volts);
    inputs.leftVelocityRPS = m_leftVelocityRPS.getValue().in(RotationsPerSecond);
  }

  @Override
  public void setLeftVelocity(double leftVelocityRPS) {
    m_leftMotor.setControl(m_velocityControl.withVelocity(leftVelocityRPS));
  };

  @Override
  public void setVoltage(double volts) {
    m_leftMotor.setVoltage(volts);

  };

  @Override
  public void setCurrentLimits(double supplyLimit) {
    m_leftMotor
        .getConfigurator()
        .apply(m_config.CurrentLimits.withSupplyCurrentLimit(supplyLimit), 0.0);
  };

  @Override
  public void setPositionFinal(int leftPosition) {
    m_leftMotor
      .setPosition(leftPosition);
      
  }
}
