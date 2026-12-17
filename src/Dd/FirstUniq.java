package Dd;
import java.util.*;

public class FirstUniq {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.nextLine();
		boolean found = false;
		HashMap<Character,Integer> hs = new HashMap();
		for(int i =0; i<s.length();i++) {
			hs.put(s.charAt(i),hs.getOrDefault(s.charAt(i),0)+1);
		}
		for(Map.Entry<Character,Integer> mn :hs.entrySet()) {
			if(mn.getValue() == 1) {
				System.out.print(mn.getKey());
				found = true;
				break;
			}
		}
		if(!found) {
			System.out.print(-1);
		}
	}

}
