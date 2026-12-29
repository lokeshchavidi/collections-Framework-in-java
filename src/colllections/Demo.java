package colllections;

import java.util.Scanner;

public class Demo {
	
	public static void main(String[] args) {
		System.out.println("Demo done");
		Scanner sc = new Scanner(System.in);
		
		int arrr [] = {4,12, 9, 16, 15, 34, 29};
		
		System.out.print("Enter Your number: ");
		int SearchElemt = sc.nextInt();
		
		for(int i= 0; i < arrr.length;i++) {
			if(arrr[i] == SearchElemt) {
				System.out.println("Element Found at Index: "+i);
				break;
			}
			else {
				System.out.println(SearchElemt+ " Not Available in Array");
			}
			break;
		}
		
	}
}
