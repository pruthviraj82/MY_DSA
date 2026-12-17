package Dd;
import java.util.*;

public class groupAnagram {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String[] arr = {"eat", "tea", "tan", "ate", "nat", "bat"};
		HashMap<String,List<String>> hs = new HashMap();
		for(String g: arr) {
			char[] ch = g.toCharArray();
			Arrays.sort(ch);
			String st = new String(ch);
			hs.putIfAbsent(st,new ArrayList());
			hs.get(st).add(g);
			
		}
		for(Map.Entry<String, List<String>> hk :hs.entrySet()) {
			System.out.println(hk.getValue());
		}
	}

}
