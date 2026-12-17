package Dsa;
import java.util.*;

public class Longestuni {
	
	static int longl(String s ) {
		int l =0;
		int max =0;
		HashSet<Character> hs = new HashSet<>();
		for(int r =0; r<s.length();r++) {
			while(hs.contains(s.charAt(r))){
				hs.remove(s.charAt(l));
				l++;
				
			}
			hs.add(s.charAt(r));
			 max = Math.max(max,r-l+1);
			
		}
		return max;
		
		
	}
	
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String S =  scan.next();
		int t = longl(S);
		System.out.print(t);

		
		
	}

}
