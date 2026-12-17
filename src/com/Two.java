package com;
import java.util.*;

public class Two {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.nextLine();
        
        int len = Integer.MIN_VALUE;
        int l = 0;
        int count = 1;
        int start = 0;
        for(int i =1; i<s.length();i++) {
        	if(s.charAt(i)==s.charAt(i-1)) {
        		
        		int lo = i-l+1;
        		if(lo>len) {
        			len = lo;
        			
        		}
        	
        		
        		l=i;
        		
        		
        	}
        	
        }
        int m =0;
        for(int k =1;k<s.length();k++) {
        	if(s.charAt(k) == s.charAt(k-1)) {
        		int ko = k-m+1;
        		if(ko == len) {
        			for(int i =m; i<k;i++) {
        				System.out.print(s.charAt(i));
        				
        			}
        			System.out.println();
        		}
        		
        		m=k;
        	}
        }
    }
}
