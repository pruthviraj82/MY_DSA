package Dsa;
import java.util.*;

public class ws_fixed {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int[] arr = {2, 1, 5, 2, 3, 2};
		int target = 7;
		int sum =0;
		int l=0;
		int max=Integer.MAX_VALUE;
		for(int i=0; i<arr.length;i++) {
			sum +=arr[i];
			while(sum>=target) {
				int len = i-l+1;
				if(len<max) {
					max = len;
				}	
				sum -= arr[l];
				l++;
			}
		
		}
		System.out.print(max);

		
		
		
		
	}

}
