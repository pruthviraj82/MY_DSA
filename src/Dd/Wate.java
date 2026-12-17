package Dd;
import java.util.*;

public class Wate {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
		int l =0;
		int r = height.length-1;
		int leftMax =0;
		int rightMax  = 0;
		int water =0;
		while(l<=r) {
			if(height[l] <= height[r]) {
				if(height[l]>= leftMax) {
					leftMax = height[l];
				}else {
					water += leftMax - height[l];
				}
				l++;
				
			}else {
				if(height[r]>=rightMax) {
					rightMax = height[r];
				}else {
					water += rightMax - height[r];
				}
				
				r--;
			}
		}
		
		System.out.print(water);
	}

}
