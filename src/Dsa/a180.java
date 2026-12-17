package Dsa;
import java.util.*;

public class a180 {
	public static void main(String[] args) {
		int[][] arr = {{1,2,3},
				       {4,5,6},
				       {7,8,9}};
		for(int i = 0; i<arr.length; i++) {
			int left = 0;
			int right = arr.length-1;
			//reversing left to right
			while(left<right) {
				int temp = arr[i][left];
				arr[i][left] = arr[i][right];
				arr[i][right] = temp;
				left++;
				right--;
			}}
			//reversing top to bottom
			for(int i =0; i<arr.length; i++) {
				int top = 0;
				int bot = arr.length-1;
				while(top<bot) {
					int temp = arr[top][i];
					arr[top][i] = arr[bot][i];
					arr[bot][i] = temp;
					top++;
					bot--;
				}
				
			}
			
			for(int i = 0; i<arr.length; i++) {
				for(int j = 0; j<arr.length; j++) {
					System.out.print(arr[i][j]+" ");
				}
				System.out.println();
			}
		
	}

}
