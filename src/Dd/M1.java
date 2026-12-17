package Dd;
import java.util.*;
public class M1 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int[] arr  = new int[n];
		for(int i =0; i<arr.length; i++) {
			arr[i] = scan.nextInt();
		}
		
		int i =0;
		int temp = 0;
		while(i<n) {
			if(arr[i]<n && arr[i]!=i) {
				temp = arr[i];
				arr[i] = arr[arr[i]];
				arr[temp] = temp;
				
			}else {
				i++;
			}
			
		}
		for(int j =0; j<arr.length;j++) {
			if(arr[j] != j) {
				System.out.print(j);
				return;
			}
			
		}
	}

}
