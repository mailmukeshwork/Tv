package org.learnjumping;

import java.util.jar.Attributes.Name;

public class JumpingStatements {
	
	protected String name() {
		
		return "Mukesh";
	}
	
	public int id() {
		// TODO Auto-generated method stub
		return 10;
	}

	public static void main(String[] args) {

		for (int i = 1; i <= 5; i++) {

			if (i == 2) {
				break; // it breaks the loop alone
			}

			System.out.println(i);

		}
//		
//		even if you give break, logics outisde the loop will still run
		System.out.println("end of program");

		for (int i = 1; i <= 5; i++) {

			if (i == 3) {
				continue; // skips the current iteration
			}

			System.out.println(i);

		}

//		even if you give continue, logics outisde the loop will still run
		System.out.println("end of program");

		for (int i = 1; i <= 5; i++) {
//			
			if (i == 3) {
				System.exit(i); // it stops the entire program
			}

			System.out.println(i);

		}
//		when the code hits system.exit(), the logics outisde the loop will not run
		System.out.println("end of program");
		System.out.println("end of program");
		System.out.println("end of program");
		
		
		String s ="mukesh";
		
		System.out.println(s.length());
		
		
		int length = s.length();
		

	}

}
