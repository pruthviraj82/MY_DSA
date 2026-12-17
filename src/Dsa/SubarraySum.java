package Dsa;



import java.util.*;

public class SubarraySum {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3};
        int k = 3;

        HashMap<Integer,Integer> hs = new HashMap();
        hs.put(0,1);
        int sum = 0;
        
        int count =0;
        for(int i =0; i<arr.length; i++) {
        	sum += arr[i];
        	int n  =  sum -k;
        	if (hs.containsKey(n)) {
        		count += hs.get(n);
        	}
        	hs.put(sum,hs.getOrDefault(sum, 0)+1);
        	
        }
        System.out.print(count);
    }
}