package strategy_pattern.With_StrategyPattern.strategy;

public class NormalDriveStrategy implements DriveStrategy {
    public void drive() {
        System.out.println("Normal drive....");
    }
}
