package Dd;
import java.util.*;

public class wsnon {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.nextLine();
		int k = scan.nextInt();
		int max =0;
		int l=0;
		int answer =0;
		HashMap<Character, Integer> hs =  new HashMap();
		for(int i=0; i<s.length();i++) {
			hs.put(s.charAt(i),hs.getOrDefault(s.charAt(i), 0)+1);
			
			max = Math.max(max, hs.get(s.charAt(i)));
			
			
			while((i-l+1)-max>k) {
				char u = s.charAt(l);
				hs.put(s.charAt(l),hs.get(u)-1);
				if(hs.get(u)==0) {
					hs.remove(u);
				}
				l++;
				
			}
			answer = Math.max(max, i-l+1);
			
			
		}
		System.out.println(answer);
	}

}
