package com;
import java.util.*;
public class Amagron {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		String s1 = scan.nextLine();
		String s2 = scan.nextLine();
		TreeMap<Character,Integer> t1 = new TreeMap<>();
		TreeMap<Character,Integer> t2 = new TreeMap<>();
		char[] arr = s1.toCharArray();
		for(int i =0; i<arr.length;i++) {
			if(t1.containsKey(arr[i])) {
				int c = t1.get(arr[i]);
				t1.put(arr[i], c+1);
				
			}else {
				t1.put(arr[i], 1);
			}
		}
		LinkedList<Map.Entry<Character,Integer>> ll = new LinkedList<>(t1.entrySet());
		Collections.sort(ll,(a,b)->b.getValue()-a.getValue());
		
		
		
		char[] arr2 = s2.toCharArray();
		for(int i =0; i<arr2.length;i++) {
			if(t2.containsKey(arr2[i])) {
				int k = t2.get(arr2[i]);
				t2.put(arr2[i], k+1);
				
			}else {
				t2.put(arr2[i], 1);
			}
		}
		LinkedList<Map.Entry<Character,Integer>> l2 = new LinkedList<>(t2.entrySet());
		Collections.sort(l2,(a,b)->b.getValue()-a.getValue());
		

		if(ll.equals(l2)) {
			System.out.print("yes both are amagron");
			
		}
		
		
	}

}
