package Dsa;
import java.util.*;

public class ws7 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String[] arr = {"eat", "tea", "tan", "ate", "nat", "bat"};
		HashMap<String,List<String>> hs = new HashMap<>();
		
		for(int i =0; i<arr.length; i++) {
			char[] ch = arr[i].toCharArray();
			Arrays.sort(ch);
			String m = new String(ch);
			if(hs.containsKey(m)) {
				hs.get(m).add(arr[i]);
			}else {
				hs.put(m,new ArrayList());
				hs.get(m).add(arr[i]);
			}
		}
		
		for(Map.Entry<String,List<String>> k : hs.entrySet()) {
			List<String> d = k.getValue();
			
		}
		
		
		
		
	}

}
