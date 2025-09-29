package javapractice;

public class Leftzeroelement {

	
		public static void main(String[] args) {

			int[] a = { 1, 3, 0, 4, 9, 0, 6, 0 };

			int n = a.length;

			int index = n - 1;

			for (int i = n - 1; i >= 0; i--) {

				if (a[i] != 0) {
					a[index] = a[i];
					index--;

				}
			}
			while (index >= 0) {
				a[index] = 0;
				index--;

			}

			System.out.print("Array:");
			for (int num : a) {
				System.out.print(num + " ");
			}
		}
	}
