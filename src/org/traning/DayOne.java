package org.traning;

public class DayOne {

	public static void main(String[] args) {

		// Find duplicate elements in a list
		// input:[1,2,2,3,4,4,5]
		// output:[2,4]

		int[] a = { 1, 2, 2, 3, 4, 4, 5 };
		int num = a.length;
		boolean temp;
		System.out.print("[");

		for (int i = 0; i < num; i++) {
			temp = false;
			for (int j = i + 1; j < num; j++) {
				if (a[i] == a[j]) {
					temp = true;
					break;
				}
			}
			if (temp) {
				boolean temp1 = false;
				for (int k = 0; k < i; k++) {
					if (a[i] == a[k]) {
						temp1 = true;
						break;
					}
				}
				if (!temp1) {
					System.out.print(a[i] + " ");
				}
			}
		}
		System.out.print("]");

	}

}
