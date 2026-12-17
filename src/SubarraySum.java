import java.util.Scanner;

public class SubarraySum {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int [] arr = new int [n];
		for(int i=0; i<arr.length;i++) {
			arr[i] = scan.nextInt();
			
		}
		int l = scan.nextInt();
		
		
		for(int i=arr.length-1;i>=0; i--) {
			int sum =0;
			for(int j=i; j<arr.length;j++) {
				sum = sum + arr[j];
				
				if(sum == l) {
					for(int k =i;k<=j;k++) {
						System.out.print(arr[k]);
					}
				}
			}
		}
		
		
	}

}
