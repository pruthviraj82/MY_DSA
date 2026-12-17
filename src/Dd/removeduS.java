package Dd;
import java.util.*;

public class removeduS {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int[] arr = {1,1,2,2,3,3,4};
		int l= 0;
		for(int i = 1; i<arr.length;i++) {
			if(arr[l]== arr[i]) {
				
			}else {
				l++;
				arr[l] = arr[i];
			}
		}
		for(int i = 0; i<=l;i++) {
			System.out.print(arr[i]);
		}
		
	}

}
