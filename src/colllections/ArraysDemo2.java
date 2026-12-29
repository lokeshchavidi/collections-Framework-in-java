package colllections;

import java.util.Scanner;

public class ArraysDemo2 {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Enter array size:");
	        int size = sc.nextInt();

	        int[] arr = new int[size];

	        for (int i = 0; i < arr.length; i++) {

	            System.out.println("Enter element at index " + i);
	            arr[i] = sc.nextInt();

	            System.out.println("Element is: " + arr[i]);
	        }

	        sc.close();
	}
}
