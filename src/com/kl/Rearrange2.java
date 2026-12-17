package com.kl;

import java.util.Scanner;

public class Rearrange2 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		
		int [] arr = {-3,5,-1,2,-8,-7};
	
		int j =0;
		int[] sl = new int[arr.length];
		
		for(int i=0; i<arr.length;i++) {
			if(arr[i]<0) {
				
				sl[j]= arr[i];
				j++;
				
			}
		}
		for(int i =0; i<arr.length;i++) {
			if(arr[i]>0) {
				sl[j] = arr[i];
				j++;
			}
		}
		for(int i =0; i<sl.length;i++) {
			System.out.print(sl[i] + " ");
		}
	}

}
