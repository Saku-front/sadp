package Slip12;

public class DecoratorPatternTest {
    public static void main(String[] args) {
        System.out.println("Sports Car:");
        Car sportsCar = new SportsCar(new BasicCar());
        sportsCar.assemble();

        System.out.println("\n\nLuxury Car:");
        Car luxuryCar = new LuxuryCar(new BasicCar());
        luxuryCar.assemble();

        System.out.println("\n\nSports + Luxury Car:");
        Car sportsLuxuryCar = new LuxuryCar(new SportsCar(new BasicCar()));
        sportsLuxuryCar.assemble();
    }
}
