package accentur;
import java.util.*;
public class Diff {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int k = scan.nextInt();
		int m = scan.nextInt();
		int [] arr = new int[n];
		for(int i=0; i<arr.length;i++) {
			arr[i]= scan.nextInt();
		}
		int max =0;
		int min =0;
		
		boolean found = false;
		
		for(int i=0; i<arr.length-1;i++) {
			for(int j = i+1;j<arr.length;j++) {
				if(j-i+1 == k) {
					max = arr[i];
					min = arr[j];
					for(int l=i;l<=j;l++) {
						if(arr[l]>max) {
							max = arr[l];
						}
						if(arr[l]<min) {
							min = arr[l];
						}
						
					}
					if(max-min == m) {
						for(int l=i; l<=j;l++) {
							System.out.print(arr[l]+" ");
						}
						System.out.println();
						found = true;
					}
					
					
					}
				}
			}
		if(!found) {
			System.out.print("None");
		}
	
		}
		
	}


