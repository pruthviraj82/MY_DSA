package Dsa;
import java.util.*;

public class NextG {
	public static void main(String[] args) {
		Scanner scan   = new Scanner(System.in);
		int[] arr = {2,3,4,5,4,7,7,7};
		int [] result = new int[arr.length];
		Stack<Integer> st = new Stack();
		for(int i = arr.length-1; i>= 0;  i--) {
			while(!st.isEmpty() && st.peek()<arr[i]) {
				st.pop();
			}
			if(!st.isEmpty()) {
				result[i] = st.peek();
			}else {
				result[i] = -1;
			}
			st.push(arr[i]);
			
		}
		
		for(int k : result) {
			System.out.print(k+" ");
		}
	}

}
