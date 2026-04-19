class LuxuryBus extends Bus {
    LuxuryBus(String brand, int fuelLevel) {
        super(brand, fuelLevel);
    }

    @Override
    void accelerate() {
        speed += 12;
        System.out.println(brand + " luxury bus smoothly accelerates to " + speed + " km/h");
    }

    @Override
    void gas() {
        fuelLevel += 25;
        System.out.println(brand + " luxury bus refueled. Fuel: " + fuelLevel);
    }
}

