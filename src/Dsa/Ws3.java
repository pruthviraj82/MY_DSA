package Dsa;
import java.util.*;

public class Ws3 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
		int k = 3;
		int max = Integer.MIN_VALUE;
		for(int i = 0; i<=arr.length-k; i++) {
			for(int j = i; j<i+k;j++) {
				max = Math.max(max, arr[j]);
				
			}
			System.out.println(max);
			
			
		}
	
		
		
		
	}

}
