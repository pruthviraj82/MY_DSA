import java.util.Scanner;
public class SumKLong {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int[] arr = {3,4,7,2,-3,1,4,2};
		int sum = 0;
		int maxlength =0;
		int bestStart = 0;
		int bestEnd = 0;
		
		
		for(int i = 0; i<arr.length;i++) {
			sum = 0;
			for(int j=i;j<arr.length;j++) {
				sum += arr[j];
			
			if(sum == n) {
				int len = j-i+1;
			
			
			if(len >maxlength) {
				maxlength = len;
				bestStart = i;
				bestEnd = j;
				
			}
			}
			}
			
		}
		for(int i = bestStart; i<=bestEnd;i++) {
			System.out.print(arr[i]);
		}
		
	}

}
