package Dd;
import java.util.*;


public class allMissing {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int [] arr = {1,3,4,2,2};
		int i =0;
		while(i<arr.length) {
			int ct = arr[i]-1;
			if(arr[ct]!= arr[i]) {
				int temp = arr[ct];
				arr[ct] = arr[i];
				arr[i] = temp;
			}else {
				if(ct != i) {
					System.out.print(arr[i]);
				}
				i++;
			}
		}
		
	}

}
