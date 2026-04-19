class SportsCar extends Vehicle implements Automobile {
    SportsCar(String brand, int fuelLevel) {
        super(brand, fuelLevel);
    }

    @Override
    void accelerate() {
        speed += 30;
        System.out.println(brand + " sports car accelerates to " + speed + " km/h");
    }

    @Override
    void stop() {
        speed = 0;
        System.out.println(brand + " sports car stops.");
    }

    @Override
    void gas() {
        fuelLevel += 15;
        System.out.println(brand + " sports car refueled. Fuel: " + fuelLevel);
    }

    @Override
    public void openDoors() {
        System.out.println("Sports car doors opened.");
    }

    @Override
    public void playMusic() {
        System.out.println("Sports car is blasting music.");
    }

    @Override
    public void turnOnAC() {
        System.out.println("Sports car AC turned on.");
    }
}

