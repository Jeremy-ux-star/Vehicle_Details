class SchoolBus extends Bus {
    SchoolBus(String brand, int fuelLevel) {
        super(brand, fuelLevel);
    }

    @Override
    void accelerate() {
        speed += 8;
        System.out.println(brand + " school bus carefully accelerates to " + speed + " km/h");
    }

    @Override
    void gas() {
        fuelLevel += 15;
        System.out.println(brand + " school bus refueled. Fuel: " + fuelLevel);
    }
}

