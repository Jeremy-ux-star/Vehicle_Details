class Bus extends Vehicle {
    Bus(String brand, int fuelLevel) {
        super(brand, fuelLevel);
    }

    @Override
    void accelerate() {
        speed += 10;
        System.out.println(brand + " bus accelerates to " + speed + " km/h");
    }

    @Override
    void stop() {
        speed = 0;
        System.out.println(brand + " bus stops.");
    }

    @Override
    void gas() {
        fuelLevel += 20;
        System.out.println(brand + " bus refueled. Fuel: " + fuelLevel);
    }
}

