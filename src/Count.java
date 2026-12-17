import java.util.*;
public class Count {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int n = scan.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i<arr.length; i++) {
			arr[i] = scan.nextInt();
			
		}
		HashMap<Integer, Integer> hs = new HashMap<Integer,Integer>();
		for(int i = 0; i<arr.length; i++) {
			hs.put(arr[i],hs.getOrDefault(arr[i],0)+1);
			
		}
		LinkedList<Map.Entry<Integer,Integer>> li = new LinkedList<>(hs.entrySet());
		Collections.sort(li,(a,b)->b.getValue() - a.getValue());
		for(Map.Entry<Integer,Integer> os: li) {
			System.out.println(os.getKey()+" "+os.getValue());
		}
		

		
	}

}
