package Dsa;
import java.util.*;

public class Fitness {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int energy  = scan.nextInt();
		int n = scan.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i<arr.length; i++) {
			arr[i] = scan.nextInt();
		}
		Arrays.sort(arr);
		int done = 0;
		for(int i = arr.length-1; i>=0; i--) {
			for(int rep = 0; rep<2; rep++) {
				energy -= arr[i];
				done++;
				if(energy<=0) {
					System.out.print(done);
					return;
				}
				
			}
		
		}
		
		if(energy >= 1) {
			System.out.print(-1);
		}
		
		
	}

}
