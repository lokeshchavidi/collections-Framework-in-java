package colllections;

import java.util.Scanner;

public class ArraysDemo1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// fixed size & values
		
//		int Num[] = {10,20 , 30, 40, 50, 60, 70};
//		
//		System.out.println("Array ELements: "+Num.length);
//		
//		for(int i =0; i<Num.length; i++) {
//			int n = Num[i];
//			System.out.println(+ n);
//		}
		
		//fixed array size but values is our wish
		int sum[] = new int[5];
		
		for(int k =0; k < sum.length;k++) {
			System.out.println("enter element at index "+sum[k] +" of");
			sum[k] = sc.nextInt();
		}
		
		for(int i=0; i<sum.length;i++) {
			System.out.println("Array Element at "+sum[i]);
		}

	}

}
