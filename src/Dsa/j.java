package Dsa;
import java.util.*;


public class j {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Stack<Character> st  = new Stack();
		String s = scan.nextLine();
		for(int i = 0; i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch == '(' || ch == '{' || ch == '[') {
				st.push(ch);
			}else {
				if(st.isEmpty()) {
					System.out.print(i);
					break;
				}
				if(ch == ')' && st.peek() == '(' ||ch == ']' && st.peek() == '[' || ch == '}' && st.peek() == '{'   ) {
					st.pop();
				}else {
					System.out.print(i);
					break;
				}
				
				
			}
			
		}
		
		if(!st.isEmpty()) {
			System.out.print("sorry");
		}else {
			System.out.print("okk");
		}
		
		
		
	}

}
