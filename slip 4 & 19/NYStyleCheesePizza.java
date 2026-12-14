package Slip4AndSlip19;

public class NYStyleCheesePizza extends Pizza {

    public NYStyleCheesePizza() {
        name = "NY Style Sauce and Cheese Pizza";
    }

    @Override
    public void cut() {
        System.out.println("Cutting the pizza into diagonal slices (NY Style)");
    }
}
