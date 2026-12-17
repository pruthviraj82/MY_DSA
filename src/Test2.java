import java.util.*;
public class Test2 {
	public static void main(String[] args) {
		
		int[] arr = {4,3,4,4,5,5,3,2};
		LinkedHashMap<Integer,Integer> map = new LinkedHashMap();
		for(int i=0;i<arr.length;i++) {
			if(map.containsKey(arr[i])) {
				int n = map.get(arr[i]);
				int m = n+1;
				map.put(arr[i],m);
			}else {
				map.put(arr[i],1);
			}
		}
		for(map Entry.entrySet()) {
			entry.getKey()%2 !=0){
				print key;
			}
			
		}
	}

}
