package Slip12;

public class SportsCar extends CarDecorator {

    public SportsCar(Car decoratedCar) {
        super(decoratedCar);
    }

    @Override
    public void assemble() {
        super.assemble();
        System.out.print(". Adding features of Sports Car");
    }
}
