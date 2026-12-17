package Dsa;
import java.util.*;

public class array {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n1= scan.nextInt();
		int[] arr = new int[n1];
		for(int i = 0; i<arr.length; i++) {
			arr[i] = scan.nextInt();
		}
		int n2 = scan.nextInt();
		int [] arr2 = new int [n2];
		for(int i = 0; i<arr.length; i++) {
			arr2[i] = scan.nextInt();
		}
		int[] sr = new int [arr.length+arr2.length];
		int k =0;
		for(int i =0; i<arr.length; i++) {
			sr[k++] = arr[i];
		}
		for(int i =0; i<arr2.length; i++) {
			sr[k++] = arr2[i];
		}
		Arrays.sort(sr);
		int n = scan.nextInt();
		int count = 0;
		for(int i = sr.length-1; i>=0;i--) {
			count++;
			if(count == n) {
				System.out.print(sr[i]);
			}
		}
	}

}
