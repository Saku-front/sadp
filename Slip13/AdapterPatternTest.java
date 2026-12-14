package Slip13;

public class AdapterPatternTest {
	
    public static void main(String[] args) {
    	
        SocketAdapter adapter = new SocketClassAdapterImpl();

        Volt v3 = adapter.get3Volt();
        Volt v12 = adapter.get12Volt();
        Volt v120 = adapter.get120Volt();

        System.out.println("3V Output  : " + v3.getVolts() + "V");
        System.out.println("12V Output : " + v12.getVolts() + "V");
        System.out.println("120V Output: " + v120.getVolts() + "V");
        
    }
}
