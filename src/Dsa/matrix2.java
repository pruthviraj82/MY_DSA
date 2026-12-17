package Dsa;
import java.util.*;
public class matrix2 {
	public static void main(String[] args) {
		int[][] arr = {
    		    {1, 2, 3},
    		    {4, 5, 6},
    		    {7, 8, 9}
    		};
		int top = 0;
		int bottom = arr.length-1;
		int left = 0;
		int right = arr[0].length-1;
	
		while(top<bottom && left<right) {
			for(int j = left; j<= right; j++) {
				System.out.print(arr[top][j]+" ");
			}
			top++;
			for(int i = top; i<=bottom;i++) {
				System.out.print(arr[i][right]+" ");
			}
			right--;
			for(int i = right;i>= left; i--) {
				System.out.print(arr[bottom][i]+ " ");
				
			}
			bottom--;
			for(int j = bottom;j>= top;j--) {
				System.out.print(arr[j][left]+" ");
			}
			left++;
			
		}
	}

}
