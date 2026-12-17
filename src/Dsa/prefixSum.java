package Dsa;
import java.util.*;

public class prefixSum {
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		int[] arr = {2, 4, 6, 8, 10};
		Stack<Integer> st= new Stack();
		st.push(arr[0]);
		for(int i = 1; i<arr.length;  i++) {
			arr[i] = arr[i] + st.pop();
			st.push(arr[i]);
			
		}
		int a = scan.nextInt();
		int b = scan.nextInt();
		System.out.print(arr[b-1]-arr[(a-2)%arr.length]);

      
	}

}
