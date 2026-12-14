package Slip16;

import java.util.Scanner;

public class ObserverPatternTest {
    public static void main(String[] args) {
        DecimalNumber decimalNumber = new DecimalNumber();

        // Attach observers
        decimalNumber.attach(new BinaryObserver());
        decimalNumber.attach(new OctalObserver());
        decimalNumber.attach(new HexObserver());

        Scanner scanner = new Scanner(System.in);
        char choice;

        do {
            System.out.print("\nEnter a decimal number: ");
            int input = scanner.nextInt();
            decimalNumber.setNumber(input);

            System.out.print("\nChange number again? (y/n): ");
            choice = scanner.next().charAt(0);
        } while (choice == 'y' || choice == 'Y');

        scanner.close();
    }
}
