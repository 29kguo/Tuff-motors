
import java.util.HashMap;

import frc.robot.Util.SubsystemProfiles;
import frc.robot.subsystems.MotorsA.MotorsAIO;
import frc.robot.subsystems.MotorsB.MotorsBIO;

public class RobotState {
  private MotorsAIO m_MotorA;
  private MotorsBIO m_MotorB;

  private static RobotState m_instance;
  private SubsystemProfiles<RobotAction> m_profiles;

  public enum RobotAction {
    kForward,
    kBackward,
    kPositionOne,
    kIdle
  }

  public static void startInstance(
      MotorsAIO motorA,
      MotorsBIO motorB) {
    // m_instance = new RobotState(drive, turret, kicker, spindexer, intake, climb,
    // vision);
    m_instance = new RobotState(motorA, motorB);
  }

  public static RobotState getInstance() {
    return m_instance;
  }

  private RobotState(
      MotorsAIO motorA,
      MotorsBIO motorB) 
      
      {
    m_MotorA = motorA;
    m_MotorB = motorB;

    HashMap<RobotAction, Runnable> hash = new HashMap<>();
    hash.put(RobotAction.kForward, () -> {
    });
    hash.put(RobotAction.kBackward, () -> {
    });
    hash.put(RobotAction.kPositionOne, () -> {
    });
    hash.put(RobotAction.kIdle, () -> {
    });

    m_profiles = new SubsystemProfiles<RobotState.RobotAction>(hash, RobotAction.kIdle);


  }
        public void updateRobotAction(RobotAction action) {
    MotorsAIO newMotorsAIO = //.kDefault;
    MotorsBIO newmotorsBIO = //State.kIdle;
}
}

