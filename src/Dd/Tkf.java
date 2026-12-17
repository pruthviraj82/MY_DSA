package Dd;
import java.util.*;

public class Tkf {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int arr [] = {1,1,1,2,2,3};
		int k = scan.nextInt();
		HashMap<Integer,Integer> hs = new HashMap<>();
		
		for(int i =0; i<arr.length; i++) {
			hs.put(arr[i],hs.getOrDefault(arr[i],0)+1);
			
		}
		LinkedList<Map.Entry<Integer,Integer>> li = new LinkedList(hs.entrySet());
		Collections.sort(li,(a,b)-> b.getValue()-a.getValue());
		for(Map.Entry<Integer,Integer> op : li) {
			if(op.getValue()<= k ) {
				System.out.print(op.getKey()+" ");
			}
		}
		
	}

}
