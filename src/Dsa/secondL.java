package Dsa;
import java.util.*;
public class secondL {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int[] arr = new int[n];
		for( int i =0; i<arr.length; i++) {
			arr[i] = scan.nextInt();
		}
		int a = 0; 
		int b = 0;
		int temp = 0;
		for(int i = 0 ;i<arr.length; i++) {
			if(arr[i]>a) {
				temp = a;
				a= arr[i];
				b = temp;
			}else if(arr[i]>b && arr[i]!=a) {
				b = arr[i];
			}
			
		}
		System.out.print(b);
	}

}
