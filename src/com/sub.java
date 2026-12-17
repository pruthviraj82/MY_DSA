package com;
import java.util.*;

public class sub {
public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	int[] arr = {2,1,5,1,3,2};
	int k = 7;
	int sum =0;
	int min = Integer.MAX_VALUE;
	int y =0;
	int start =0;
	int gum =0;
	int end =0;
	for(int s = 0;s<arr.length;s++) {
		sum += arr[s];
		while(sum>=k) {
			int len = s-y+1;
			if(len<min) {
				min = len;
				start = y;
				end = s;
				gum= sum;
			}
			sum -= arr[y];
			y++;
			
			
			
			
		}
		
	}
	System.out.println(min +" "+ gum);
	for(int i=start;i<=end;i++) {
		System.out.print(arr[i]+" ");
		
	}
	
}
}
