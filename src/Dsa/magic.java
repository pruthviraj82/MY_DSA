package Dsa;
import java.util.*;

public class magic {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int max = Integer.MIN_VALUE;
		String s = scan.nextLine();
		int start = 0;
		String jkl = "";
		String result = "";
		HashMap<String ,Integer> hs = new HashMap();
		for(int i = 1; i<s.length(); i++) {
			if(s.charAt(i) == s.charAt(i-1)) {
				jkl = s.substring(start ,i);
				hs.put(jkl,jkl.length());
				if(jkl.length()>max) {
					max = jkl.length();
					
					
					
				}
				start = i;
				
				
			}
		}
		jkl = s.substring(start);
		hs.put(jkl,jkl.length());
		if(jkl.length()>max) {
			max =  jkl.length();
			
		}
		LinkedList<Map.Entry<String,Integer>>li = new LinkedList(hs.entrySet());
		for(Map.Entry<String,Integer> op:li) {
			if(op.getValue()== max) {
				System.out.println(op.getKey()+" "+op.getValue());
			}
		}
		
	}

}
