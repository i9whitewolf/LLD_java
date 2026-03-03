package strategy_pattern.With_StrategyPattern;

import strategy_pattern.With_StrategyPattern.strategy.DriveStrategy;
import strategy_pattern.With_StrategyPattern.strategy.NormalDriveStrategy;
import strategy_pattern.With_StrategyPattern.strategy.SportsDriveStrategy;

public class Vehicle {
    public DriveStrategy driveStrategy;

    public Vehicle(DriveStrategy driveStrategy){
        this.driveStrategy = driveStrategy;
    }
    public void drive() {
        driveStrategy.drive();
    }

    public static void main(String[] args) {
        Vehicle swiftdezire = new Vehicle(new NormalDriveStrategy());
        Vehicle porshe = new Vehicle(new SportsDriveStrategy());
        Vehicle lambo = new Vehicle(new SportsDriveStrategy());
        Vehicle alto = new Vehicle(new NormalDriveStrategy());
        swiftdezire.drive();
        porshe.drive();
        lambo.drive();
        alto.drive();   

    }
}
