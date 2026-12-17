import java.util.*;
public class P12 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n  = scan.nextInt();
		int[] arr  = new int[n];
		for(int i=0; i<arr.length;i++) {
			arr[i] = scan.nextInt();
			
		}
		int count =1; 
		int maLen = 0;
		

		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>=arr[i-1]) {
				count++;
			}else {
				count = 1;
			}
			maLen = Math.max(maLen,count);
		}
		System.out.print(maLen);
	}

}
