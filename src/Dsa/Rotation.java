package Dsa;
import java.util.*;


public class Rotation {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int[] arr = new int[n];
		for (int i =0; i<arr.length;i++) {
			arr[i] = scan.nextInt();
			
		}
		int k = scan.nextInt();
		int count = 0;

		
		 for(int r =0; r<k; r++) {
			 for(int i =0; i<arr.length-1;i++) {
				 if(arr[(r+i)%n] == arr[(((r+i)%n)+1)%n]) {
					 count++;
					 
				 }
				 
			 }
			
		 }
		 System.out.print(count);

	}

}
