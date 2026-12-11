package frc.robot.subsystems.MotorsA;

import java.util.HashMap;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.MotorsA.MotorsAIO.MotorsInputs;
import org.littletonrobotics.junction.Logger;

import com.google.flatbuffers.Constants;

public class MotorsA extends SubsystemBase{
    private MotorsAIO m_motorA;
    private MotorsInputsAutoLogged m_motorsAInputs;
    private Rotation2d m_desiredPosition = new Rotation2d();

    public enum MotorAState{
        kIdle,
        kForward,
        kPositionOne;
    }
      public MotorsA(MotorsAIO motorA) {
        m_motorA = motorA;
        m_motorsAInputs = new MotorsInputsAutoLogged();

        HashMap<MotorAState, Runnable> hash = new HashMap<>();
    hash.put(MotorAState.kIdle, this::idlePeriodic);
    // hash.put(MotorAState.kForward, this::forwardPeriodic);
    //     hash.put(MotorAState.kPositionOne, this::positionOnePeriodic);
}

  public void idlePeriodic() {
    //m_motorA.setSpeed(Constants.kIdleSpeed.getAsDouble());
  }}
