public class Main {
    public static void main(String[] args) {
        Sedan mySedan = new Sedan("Toyota", 50);

        // Overriding
        mySedan.accelerate();

        // Overloading
        mySedan.accelerate(25);

        mySedan.stop();
        mySedan.gas();
        mySedan.openDoors();
        mySedan.playMusic();
        mySedan.turnOnAC();

        // Extra: show polymorphism
        Vehicle v1 = new SportsCar("Ferrari", 40);
        Vehicle v2 = new LuxuryBus("Mercedes", 60);

        v1.accelerate(); // SportsCar version
        v2.accelerate(); // LuxuryBus version
    }
}

