class Motorcycle extends Vehicle {
    Motorcycle(String brand, int fuelLevel) {
        super(brand, fuelLevel);
    }

    @Override
    void accelerate() {
        speed += 20;
        System.out.println(brand + " motorcycle accelerates to " + speed + " km/h");
    }

    @Override
    void stop() {
        speed = 0;
        System.out.println(brand + " motorcycle stops.");
    }

    @Override
    void gas() {
        fuelLevel += 5;
        System.out.println(brand + " motorcycle refueled. Fuel: " + fuelLevel);
    }
}

