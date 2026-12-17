import java.util.Scanner;

public class SubArray {
	public static void main(String[] args) {
		Scanner scan  = new Scanner(System.in);
		int min = Integer.MIN_VALUE;
		int add =0;
		int[] arr = {3,4,5,5,6,8,9};
		for(int i=0; i<arr.length;i++) {
			for(int j=i;j<arr.length;j++) {
				add =0;
				
				for(int k=i; k <= j;k++) {
					add += arr[k];
					
				}
				if(add>min) {
				min = add;
				}
				
				
				
			}
	
		}
		System.out.print(min);
	
	
	}

}
