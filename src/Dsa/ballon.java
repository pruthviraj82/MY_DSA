package Dsa;
import java.util.*;

public class ballon {
	public static void main(String[] args) {
		
		int[][] arr = {{1,2},{3,4},{5,6},{7,8}};
		if(arr.length == 0) {
			System.out.print(0);
			return;
		}
		Arrays.sort(arr,(a,b) ->a[1]-b[1]);
		
		int arrow = 1;
		int at = arr[0][1];
		for(int i = 1; i<arr.length; i++) {
			if(arr[i][0] > at) {
				arrow++;
				at = arr[i][1];
			}
			
		}
		
		System.out.print(arrow);
	}

}
