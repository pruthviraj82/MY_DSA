package accentur;
import java.util.*;
public class LongestPal {
	static boolean isPallindrome(String s,int i,int j){
		while(i<j) {
			if(s.charAt(i)!=s.charAt(j)) {
				return false;
			}
			i++;
			j--;
		}
		return true;
	}
	
	
	public static void main(String[] args) {
		Scanner scan  =new Scanner(System.in);
		String s = scan.nextLine();
		String m = "";
		for(int i=0; i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch>='a'&&ch<='z') {
				m+=s.charAt(i);
				
				
			}
		}
		int start  = 0;
		int end = 0;
		int maxLength =0;
		
		for(int i=0;i<m.length();i++) {
			for(int j=i;j<m.length();j++) {
				for(int k = i;k<j;k++) {
					if(isPallindrome(m,i,j)) {
						int len = j-i+1;
						if(len>maxLength) {
							maxLength = len;
							start = i;
							end = j;
							
							
						}
						
					}
				}
			}
		}
		for(int i = start;i<=end;i++) {
			System.out.print(m.charAt(i));
		}
		
	}
	

}
