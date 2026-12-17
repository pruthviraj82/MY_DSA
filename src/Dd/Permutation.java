package Dd;
import java.util.*;

public class Permutation {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s1 = scan.nextLine();
		String s2 = scan.nextLine();
		HashMap<Character,Integer> hs = new HashMap();
		HashMap<Character,Integer> hs2 = new HashMap();
		
		for(int i =0; i<s1.length();i++) {
			hs.put(s1.charAt(i),hs.getOrDefault(s1.charAt(i),0)+1);
			
		}
		int l =0;
		
		for(int i =0; i<s2.length();i++) {
			hs2.put(s2.charAt(i),hs2.getOrDefault(s2.charAt(i),0)+1);
			
			if(i-l+1 >s1.length()) {
				hs2.put(s2.charAt(l),hs2.get(s2.charAt(l))-1);
				if(hs2.get(s2.charAt(l))==0) {
					hs2.remove(s2.charAt(l));
				}
				l++;
			}
			
			if(i-l+1 == s1.length()) {
				
				if(hs.equals(hs2)) {
					System.out.print("this is permutation"+" "+(i-l+1));
					
				}else {
					System.out.print("not a permutation");
				}
				return;
			}
			
			
		}
	}

}
