public class Vehicle {
    public void drive() {
        System.out.println("Normal drive....");
    }

    public static void main(String[] args) {
        Vehicle swiftdezire = new Vehicle();
        Vehicle porshe = new SportsCar();
        Vehicle lambo = new SportsCar();
        Vehicle alto = new NormalCar();
        swiftdezire.drive();
        porshe.drive();
        lambo.drive();
        alto.drive();

    }
}