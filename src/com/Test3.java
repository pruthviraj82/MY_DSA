package com;
import java.util.*;

public class Test3 {
	public static void main(String[] args) {
		Scanner scan = new  Scanner(System.in);
		
		String mi = scan.nextLine();
		String s ="";
		int len =0;
		int maxlen =0;
		int start =0;
		int end =0;
		for(int i=0; i<mi.length();i++) {
			s="";
			for(int j=i;j<mi.length();j++) {
				char ch = mi.charAt(j);
				if(s.indexOf(ch)==-1) {
					s +=ch;
					len = j-i+1;
					if(len>maxlen) {
						 maxlen = len;
						 start = i;
						 end = j;
						
					}
					
					
					
				}
				
			}

			
		}
		for(int i=start;i<=end;i++) {
			System.out.print(s.charAt(i));
		}
		System.out.println();
	}

}
