package Slip1AndSlip20;

public class LowerCase implements ToLowerDecorator{

	@Override
	public void lower(String ch) {
		// TODO Auto-generated method stub
		
		ch=ch.toLowerCase();
		System.out.println("in Lower Case: "+ch);
		
	}
	
	
	
}