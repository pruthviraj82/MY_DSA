package Dsa;
import java.util.*;

public class Choclate {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		 int n = sc.nextInt();

	        int[] arr = new int[n];

	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }
	        
	        Arrays.sort(arr);
	        int m = sc.nextInt();
	        int min  = Integer.MAX_VALUE;
	        int s= 0;
	        for(int i=0; i<=arr.length-m;i++) {
	        	int len = arr[i+m-1]-arr[i];
	        	if(len<min) {
	        		min = len;
	        		s = i;
	        		
	        	}
	        }
	        for(int i=s;i<s+m;i++) {
	        	System.out.print(arr[i]);
	        }
		
	}

}
