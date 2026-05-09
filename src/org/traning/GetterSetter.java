package org.traning;

public class GetterSetter {

	public static void main(String[] args) {

		Encapculation el = new Encapculation();

		el.setId(123);
		el.setName("dinesh");

		int id = el.getId();
		System.out.println(id);

		String name = el.getName();
		System.out.println(name);

	}

}
