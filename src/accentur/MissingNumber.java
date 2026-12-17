package accentur;
import java.util.*;
public class MissingNumber {
	public static void main(String[] args) {
		int arr[] = {1,2,3,4,5,7};
		int sum =0;
		int tt = arr.length+1;
		int TotalSum = tt*(tt+1)/2;
		
		
		for(int i=0; i<arr.length;i++) {
			sum += arr[i];
		}
		int mis = TotalSum -sum;
		System.out.print("missing number"+mis);
	}

}
