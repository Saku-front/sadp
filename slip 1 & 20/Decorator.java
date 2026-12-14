package Slip1AndSlip20;

import java.util.Scanner;

public class Decorator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ToLowerDecorator ld = new LowerCase();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Character : ");
		String s = sc.nextLine();
		System.out.println("You Enter : "+s);
		ld.lower(s);

	}

}
