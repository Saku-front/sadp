package Slip17;

public class AbstractFactoryPatternTest {
	
    public static void main(String[] args) {
    	
        // Get normal shape factory
        AbstractFactory normalFactory = FactoryProducer.getFactory(false);

        Shape shape1 = normalFactory.getShape("RECTANGLE");
        shape1.draw();  // Output: Drawing Normal Rectangle

        Shape shape2 = normalFactory.getShape("SQUARE");
        shape2.draw();  // Output: Drawing Normal Square

        // Get rounded shape factory
        AbstractFactory roundedFactory = FactoryProducer.getFactory(true);

        Shape shape3 = roundedFactory.getShape("RECTANGLE");
        shape3.draw();  // Output: Drawing Rounded Rectangle

        Shape shape4 = roundedFactory.getShape("SQUARE");
        shape4.draw();  // Output: Drawing Rounded Square
        
    }
}
