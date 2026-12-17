package com;
import java.util.*;
import java.util.ArrayList;
public class Sorting {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int[] arr = {4, 5, 6, 5, 4, 3};
		LinkedHashMap<Integer,Integer> hm = new LinkedHashMap<>();
		for(int i=0;i<arr.length;i++) {
			if(hm.containsKey(arr[i])) {
				int lk = hm.get(arr[i]);
				hm.put(arr[i],lk+1);
			}else {
				hm.put(arr[i],1);
			}
		}
		
		LinkedList<Map.Entry<Integer,Integer>> lis = new LinkedList<>(hm.entrySet());
		Collections.sort(lis,(a,b)->
		{
			return Integer.compare(b.getValue(),a.getValue());
		}
		
				);
		for(Map.Entry<Integer,Integer>as:lis) {
			System.out.println(as.getKey()+" "+as.getValue());
		}
		
		
		
			
			
	
		
	} 


}
