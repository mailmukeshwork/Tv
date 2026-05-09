package org.mobileshowroom;

//import com.packagename.className;
//import com.bikes.BikeShowroom;

import com.bikes.*;
//* ---> means all classes

public class Sangeetha {

	private void vivo() {
		System.out.println("vivo mobile");
	}

	private void oppo() {
		System.out.println("oppo mobile");
	}

	public static void main(String[] args) {

		Sangeetha sm = new Sangeetha();
		sm.vivo();
		sm.oppo();

		Poorvika pm = new Poorvika();
		pm.samsung();
		pm.apple();

		BikeShowroom bs = new BikeShowroom();
		bs.yamaha();
		bs.bullet();

		GearBikes gb = new GearBikes();
	}
}

//Inheritance
