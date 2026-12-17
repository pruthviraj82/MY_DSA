package Dsa;
import java.util.*;

public class Rot {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int[] arr = new int[n];
		for(int i =0; i<arr.length; i++) {
			arr[i] = scan.nextInt();
		}
		int n1 = scan.nextInt();
		
		
			
			for(int j = 0; j<arr.length; j++) {
				System.out.print(arr[(n1+j)%n] + " ");
			}
			
		
		
		
	}

}
