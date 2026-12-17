package accentur;
import java.util.*;

public class Test {
	static boolean isSpecial(char m){
		return !Character.isLetterOrDigit(m);
		
	}
	
	
	
	
	static boolean isPrime(int y) {
		if(y<=1) {
			return false;
		}
		for(int i=2;i<y-1;i++) {
			if(y%i==0) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.nextLine();
		
		
		
		
		for(int len =1;len<=s.length();len++) {
		for(int i=0; i<=s.length()-len;i++) {
			
			int SpecialCount =0;
			for(int j=i;j<i+len;j++) {
				if(isSpecial(s.charAt(j))) {
					SpecialCount++;
				}}
				
				if(isPrime(SpecialCount)) {
					for(int l=i;l<i+len;l++) {
						System.out.print(s.charAt(l));
					}
					System.out.println();
			
					
			
						
					
				
			}
		}
		}
		
	}

}
