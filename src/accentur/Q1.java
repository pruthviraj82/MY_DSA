package accentur;
//missing sorted element
import java.util.*;
public class Q1 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int[] arr = new int[n];
		for(int i=0; i<arr.length;i++) {
			arr[i] = scan.nextInt();
		}
		int lk = arr.length+1;
		int sum = lk*(lk+1)/2;
		int Actual = 0;
		for(int i=0;i<arr.length;i++) {
			Actual += arr[i];
		}
		int mis = sum-Actual;
		System.out.print(mis);
		
	}

}
