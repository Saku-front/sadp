package Slip16;

public class HexObserver implements Observer {
    @Override
    public void update(int number) {
        System.out.println("Hexadecimal: " + Integer.toHexString(number).toUpperCase());
    }
}
