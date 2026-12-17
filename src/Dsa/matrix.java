package Dsa;
import java.util.*;

public class matrix {
	public static void main(String[] args) {
	int[][] arr = {{2,2,2},{2,2,2},{2,2,2}};
	int n = arr.length;
	
	
	//first row
	
	int sum = 0;
	for(int i = 0; i<arr.length;i++) {
		sum += arr[0][i];
		
	}
	
	//all rows
	
	boolean lucky = true;
	for(int i = 0; i<arr.length; i++) {
		int ar = 0;
		for(int j = 0; j<arr[i].length;j++) {
			 ar += arr[i][j];
		}
			if(ar != sum) {
				lucky = false;
			}
			
		
	}
	
	int yr = 0;
	
		for(int i = 0; i<arr.length; i++) {
			yr += arr[i][0];
		}
		int tt = 0;
		for(int j  = 0; j<arr[0].length;j++) {
			tt = 0;
			for(int i = 0; i<arr.length; i++) {
				tt += arr[i][j];
				
			}
			if(tt != yr) {
				lucky = false;
			}
		}
		
		
		if(lucky) {
			int diag1 = 0;
			int diag2 = 0;
			for(int i =0; i<arr.length; i++) {
			
				diag1 += arr[i][i];
				diag2 += arr[i][n-1-i];
					
			
			
			}
			if(diag1 != sum && diag2 != sum) {
				lucky = false;
			}
					
		}
		
	
	if(lucky) {
		System.out.print("yes the matrix is magic");
		
	}else {
		System.out.print("No");
	}

}
}
