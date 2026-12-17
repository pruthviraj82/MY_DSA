package Dsa;
import java.util.*;

public class Third {
	
	static boolean Palindrome(String s ,int i , int j) {
		while(i<j) {
			if(s.charAt(i) != s.charAt(j)) {
				return false;
			}
			i++;
			j--;
		}
		return true;
		
	}
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.nextLine();
		int count = 0;
		int max = Integer.MIN_VALUE;
		String m = "";
		LinkedList<String> li = new LinkedList();
		for(int i = 0; i<s.length()-1; i++) {
			for(int j = i+1; j<s.length();j++) {
				if(Palindrome(s,i,j)) {
					li.add(s.substring(i,j+1));
					
					
					
					
					
				}
			}
		}
		
		
	Collections.sort(li, (a,b)->{
		if(a.length()!=b.length()) {
		return b.length()-a.length();
	}
		return a.compareTo(b);
		
		
		
	});
	
	
	
	for(String op : li) {
		count++;
		if(count == 3) {
		System.out.println(op);
		}
	}

}
}
