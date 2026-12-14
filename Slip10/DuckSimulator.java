package Slip10;

public class DuckSimulator 
{
    public static void main(String[] args) 
	{
        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performQuack();
        mallard.performFly();

        System.out.println("\n--- Changing behavior at runtime ---");
        Duck model = new ModelDuck();
        model.display();
        model.performFly();
        model.setFlyBehavior(new FlyWithWings()); // Dynamic change
        model.performFly();
    }
}
