package Slip4AndSlip19;

public class PizzaTestDrive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		PizzaStore nyStore = new NYPizzaStore();
        PizzaStore chicagoStore = new ChicagoPizzaStore();

        System.out.println("\n--- Ordering NY Style Cheese Pizza ---");
        nyStore.orderPizza("cheese");

        System.out.println("\n--- Ordering Chicago Style Cheese Pizza ---");
        chicagoStore.orderPizza("cheese");

	}

}
