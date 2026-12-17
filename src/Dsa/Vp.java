package Dsa;
import java.util.*;

public class Vp {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s= scan.nextLine();
		//stack for character
		Stack<Character> st = new Stack();
		//stack integer
		Stack<Integer> si = new Stack();
		boolean found  = true ;
		
		for(int i = 0; i<s.length(); i++) {
			char ch = s.charAt(i);
			if(ch == '(' || ch == '{' || ch == '[') {
				st.push(ch);
				si.push(i+1);
				
			}else {
				if(st.isEmpty()) {
					System.out.print(i+1);
					found = false;
					break;
				}
				if(ch == ')' && st.peek()=='(' ||ch == '}' && st.peek()=='{' ||ch == ']' && st.peek()=='['  ) {
					st.pop();
					si.pop();
				}else {
					System.out.print(i+1);
					found = false;
					break;
				}
			}
			
		}
		if(found && !st.isEmpty()) {
			System.out.print(si.pop());
		}
		else if(found ) {
			System.out.print("all are okk");
		}
		
		
	}
}
