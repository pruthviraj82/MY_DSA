import java.util.Scanner;

public class SubarrySumEven {
	
	
	static boolean isPrime(int sum) {
		if(sum<=1) {
			return  false;
		}
		for(int i=2; i<=Math.sqrt(sum);i++) {
			if(sum%i==0) {
				return false;
			}}
			return true;
			
		
		
	}
	public static void main(String[] args) {
	
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		
		int [] arr = new int [n];
		for(int i=0; i<arr.length;i++) {
			arr[i] = scan.nextInt();
			
		}
		boolean found = false;
	
		
		
		for(int len =1;len<=n;len++) {
			for(int i=0;i<=n-len;i++) {
				int sum =0; 
				for(int j=i;j<i+len;j++) {
					sum += arr[j];
					
				}
				if(isPrime(sum)) {
					found = true;
					
					for(int k =i;k<i+len;k++) {
						System.out.print(arr[k]);
					}
				}
				System.out.println();
			}
			
		}
		if(!found) {
			System.out.print("none");
		}
		
		
	}

}
