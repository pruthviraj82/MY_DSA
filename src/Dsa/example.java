
package Dsa;

import java.util.*;
public class example {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int[][] arr = new int[n][2];
		
		
		int l = 0;
		for(int i =0; i<arr.length; i++) {
			for(int j = 0; j<arr[i].length;j++) {
				arr[i][j] = scan.nextInt();
			
			}
		}
		
		Arrays.sort(arr, (a,b) -> a[1] - b[1]);
		
		int start = arr[0][0];
		int end = arr[0][1];
		for(int i = 1; i<n; i++) {
			if(end > arr[i][0]) {
				end = Math.max(end,  arr[i][1]);
			}else {
				System.out.println(start +" "+ end);
				start = arr[i][0];
				end = arr[i][1];
			}
		}
		System.out.print(start + " " + end);
		
		
		
	}
}