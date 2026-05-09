package org.learnconstructor;

public class Access extends Indian {

	public Access() {
		super("saravana");
	}

	public Access(String college) {
		this(12345);
		System.out.println("college name: " + college);
	}

	public Access(int rollNo) {
		System.out.println("Roll No: " + rollNo);
	}

	public static void main(String[] args) {

		Access a = new Access();
		Access a1 = new Access("dg vaishnav");

	}

}
