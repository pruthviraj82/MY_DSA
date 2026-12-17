package Dsa;
import java.util.*;

public class magic2 {
	public static void main(String[] args) {
		Scanner  scan = new Scanner(System.in);
		String s =  scan.nextLine();
		int start = 0;
		int max = 0;
		//length
		for(int i =1; i<s.length();i++) {
			if(s.charAt(i) != s.charAt(i-1)) {
				int len = i-start;
				max = Math.max(max, len);
				
				start = i;
			}
		}
		max = Math.max(max,s.length()-start);
		
		
		
		start = 0;
		for(int i =1; i<=s.length();i++) {
			if(i == s.length()|| s.charAt(i)!=s.charAt(i-1)) {
				if(i-start == max) {
					System.out.println(s.substring(start,i));
				}
				start = i;
				
			}
			
			
		}
	}

}
