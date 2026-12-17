package Dd;
import java.util.*;

public class MostWater {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int[] arr  = new int[n];
		for(int i=0; i<arr.length; i++) {
			arr[i] = scan.nextInt();
		}
		int l =0;
		int r = arr.length-1;
		int max = 0;
		while(l<r) {
			int breadth = r-l;
			int height = Math.min(arr[l],arr[r]);
			int area = height * breadth;
			max = Math.max(max,area);
			if(arr[l]<arr[r]) {
				l++;
			}else {
				r--;
			}
			
			
			
			
			
			
		}
		System.out.print(max);
	}

}
