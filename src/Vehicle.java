abstract class Vehicle {
    String brand;
    int speed;
    int fuelLevel;

    Vehicle(String brand, int fuelLevel) {
        this.brand = brand;
        this.fuelLevel = fuelLevel;
        this.speed = 0;
    }

    abstract void accelerate();
    abstract void stop();
    abstract void gas();
}