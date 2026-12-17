package Dsa;
import java.util.*;
public class ValidPara {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.nextLine();
		Stack<Integer> st = new Stack();
		int max = 0;
		st.push(-1);
		for(int i =0; i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch == '(') {
				st.push(i);
			}else {
				st.pop();
				if(st.isEmpty()) {
					st.push(i);
				}else {
					int len = i - st.peek();
					max = Math.max(max, len);
				}
			}
		}
		System.out.print(max);
		
		
		
		

	}

}
