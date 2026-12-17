package Dsa;
import java.util.*;

public class Ws {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int[] arr = {3, 7, 90, 20, 10, 50, 40};
		int k = 3;
		int sum =0;
		for(int i=0; i<k;i++) {
			sum += arr[i];
		}
		int min = Integer.MAX_VALUE;
		if (sum <min) {
			min = sum ;
		}
		for(int i =k ; i<arr.length; i++) {
			sum = sum - arr[i-k];
			sum += arr[i];
			if(sum<min) {
				min = sum;
			}
			
		}
		System.out.print(min);
	}
}
