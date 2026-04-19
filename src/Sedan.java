class Sedan extends Vehicle implements Automobile {
    Sedan(String brand, int fuelLevel) {
        super(brand, fuelLevel);
    }

    @Override
    void accelerate() {
        speed += 15;
        System.out.println(brand + " sedan accelerates to " + speed + " km/h");
    }

    @Override
    void stop() {
        speed = 0;
        System.out.println(brand + " sedan stops.");
    }

    @Override
    void gas() {
        fuelLevel += 10;
        System.out.println(brand + " sedan refueled. Fuel: " + fuelLevel);
    }

    @Override
    public void openDoors() {
        System.out.println("Sedan doors opened.");
    }

    @Override
    public void playMusic() {
        System.out.println("Sedan is playing music.");
    }

    @Override
    public void turnOnAC() {
        System.out.println("Sedan AC turned on.");
    }

    // Overloading
    void accelerate(int boost) {
        speed += boost;
        System.out.println(brand + " sedan accelerates with boost to " + speed + " km/h");
    }
}

