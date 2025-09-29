package javapractice;

public class Allelementzero {

	

	    public static void main(String[] args) {
	        
	        int[] a = {1, 3, 0, 4, 9, 0, 6, 0};
	        
	        int index = 0;
	        
	        // Move non-zero elements to the front
	        for (int i = 0; i < a.length; i++) {
	            if (a[i] != 0) {
	                a[index] = a[i];
	                index++;
	            }
	        }
	        
	        // Fill remaining positions with 0
	        while (index < a.length) {
	            a[index] = 0;
	            index++;
	        }
	        
	        // Print the result
	        System.out.println("Array:");
	        for (int num : a) {
	            System.out.print(num + " ");
	        }
	    }
	}

	
