import java.util.*;
public class SubOdd {
	
		
		
		public static void main(String[] args) {
		
			Scanner scan = new Scanner(System.in);
			int n = scan.nextInt();
			
			int [] arr = new int [n];
			for(int i=0; i<arr.length;i++) {
				arr[i] = scan.nextInt();
				
			}
			int size = scan.nextInt();
		
			
			
			for(int len =1;len<=n;len++) {
				if(len == 3) {
				
				for(int i=0;i<=n-len;i++) {
					int sum =0; 
					for(int j=i;j<i+len;j++) {
						System.out.print(arr[j]+" ");
						
					}
					System.out.println();
					
					
					
					
					
				
				}
				}
			}
			
			
			
		}

	}

