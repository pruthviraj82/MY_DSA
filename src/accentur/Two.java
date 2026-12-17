package accentur;
import java.util.*;

public class Two {

	
	public static boolean distict(int t,int j,int [] arr) {
		int count =1;
		int e =0;
		
	for(int l=t;l<j;l++) {
		count =1;
		for(int s = l+1;s<=j;s++) {
			if(arr[l]==arr[s]) {
				count++;
			}
			
			
		}
		if(count ==1) {
			e++;
		}
		if(e>=2) {
			return true;
		}else {
			return false;
		}
	
	}
		
	}
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		
		int n = scan.nextInt();
		int[] arr = new int[n];
		for(int i=0; i<arr.length;i++) {
			arr[i] = scan.nextInt();
		}
		int len =0;
		int max = Integer.MIN_VALUE;
		int start =0; 
		int end = 0;
		
		for(int i=0; i<arr.length;i++) {
			for(int j = i+1;j<arr.length;j++) {
				if(distict(i,j,arr)) {
					len = j-i+1;
					
					if(len>max) {
						max = len;
						start = i;
						end = j;
					}
				}
			}
		}
		for(int k = start;k<=end;k++) {
			System.out.print(arr[k]+" ");
		}
	}

}
