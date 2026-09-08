package frc.robot;



import com.ctre.phoenix6.CANBus;

public final class Constants {

    public static final boolean kUseBaseRefreshManager = true;

    public static final class CurrentLimitConstants {

        public static final double CurrentLimitConstants = 35.0;
        public static final double kMotorSupplyCurrentLimit = 80.0;
        public static final double kMotorDefaultStatorCurrentLimit = 90.0;
    }

    public static final class Ports {
        public static final int leftMotorPort = 14;
        public static final int rightMotorPort = 15;
    }

    public static final class Bus {
        public static final CANBus kDriveCanivore = new CANBus("rio");
    }

    public static final class Position {
        public static final int leftPosition = 90;
        public static final int rightPosition = 180;
        
    }
}
