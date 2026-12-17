package Dsa;
import java.util.*;


public class fq {
	public static void main(String[] args) {
		int[] arr = {2,4,5,6,4,6,8,2,4,8};
		boolean[] br = new boolean[arr.length];
		int count = 0;
		for(int i =0; i<arr.length;i++) {
			if(br[i]) {
				continue;
			}
			count = 0;
			for(int j =i; j<arr.length;j++) {
				if(arr[i] == arr[j]) {
					count++;
					br[j] = true;
				}
			}
			System.out.println(arr[i]+" "+count);
			
		}
	}

}
