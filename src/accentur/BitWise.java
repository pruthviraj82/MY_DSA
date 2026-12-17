package accentur;
import java.util.*;

public class BitWise {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int n = scan.nextInt();
		int[] arr = new int[n];
		for(int i=0; i<arr.length;i++) {
			arr[i] = scan.nextInt();
		}
		int maxLen =0;
		int and = 0;
		for(int i=0; i<arr.length;i++) {
			and = arr[i];
			for(int j=i;j<arr.length;j++) {
				int s = and &arr[j];
				if(s>0) {
				maxLen = 	Math.max(maxLen,j-i+1);
				
				
				}else {
					break;
				}
				
				
			}
		}
		System.out.print(maxLen);
	}

}
