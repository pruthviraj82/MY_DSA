import java.util.*;
public class Practice1 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int n  = scan.nextInt();
		int[] arr = new int[n];
		for(int i=0; i<arr.length;i++) {
			arr[i] = scan.nextInt();
		}
		int start = 0;
		int end = 0;
		int len =0;
		int min = Integer.MAX_VALUE;
		
		int k = scan.nextInt();
		for(int i=0; i<arr.length;i++) {
			int sum = 0;
			for(int j=i;j<arr.length;j++) {
				sum += arr[j];
				if(sum == k) {
					len = j-i+1;
					if(len<min) {
						min = len;
						start = i;
						end = j;
					}
				}
				
			}
		}
		System.out.println(min);
		System.out.print("the smallest subarray is:");
		for(int i=start; i<=end;i++) {
			System.out.print(arr[i]+ " ");
		}
	}

}
