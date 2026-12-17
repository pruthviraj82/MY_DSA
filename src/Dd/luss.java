package Dd;
import java.util.*;

public class luss {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.nextLine();
		int l = 0;
		int max = Integer.MIN_VALUE;
		int start = 0;
		HashMap<Character,Integer> hs = new HashMap();
		for(int i = 0; i<s.length();i++) {
			hs.put(s.charAt(i),hs.getOrDefault(s.charAt(i), 0)+1);
			while(hs.get(s.charAt(i))>1) {
				hs.put(s.charAt(l), hs.get(s.charAt(l))-1);
				if(hs.get(s.charAt(l)) == 0) {
					hs.remove(s.charAt(l));
				}
				l++;
			}
			int len = i-l+1;
			if(len>max) {
				max = len;
				start = l;
				
			}
			
			
			
			
		}
		for(int i =start ; i<start + max;i++) {
			System.out.print(s.charAt(i));
		}
	}

}
