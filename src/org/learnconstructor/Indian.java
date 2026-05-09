package org.learnconstructor;

public class Indian {

//	class name and a constructor name must be same
//	no return type for constructor
//	constructor must be public
	public Indian() {
		System.out.println("normal constructor");
	}

	public Indian(String name) {
		this(101);
		System.out.println("Name: " + name);
	}

	public Indian(int id) {
		this();
		System.out.println("id: " + id);
	}

}
