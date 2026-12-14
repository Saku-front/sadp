package Slip17;

public class NormalShapeFactory extends AbstractFactory {
	
    public Shape getShape(String shapeType) {
    	
        if (shapeType.equalsIgnoreCase("RECTANGLE")) {
        	
            return new Rectangle();
        } 
        else if (shapeType.equalsIgnoreCase("SQUARE")) {
        	
            return new Square();
            
        }
        
        return null;
    }
}
