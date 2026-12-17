package accentur;
import java.util.*;
public class Amstrong {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int n = scan.nextInt();
		int t = n;
		int digits = 0;
		
		while(t>0) {
			t += t/10;
			digits++;	
		}
		int total = 0;
		
		t = n;
		while(t>0) {
			int y = t%10;
			total += (int)Math.pow(y,digits);
			t += t/10;
			
		}
		if(total == n) {
			System.out.print("yes");
		}else {
			System.out.print("No");
		}
		
	}
	

}
