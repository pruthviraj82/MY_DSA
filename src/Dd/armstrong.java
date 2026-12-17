package Dd;
import java.util.*;

public class armstrong {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int temp = n;
		int digit = 0;
		int sum =0;
		while(temp > 0) {
			temp = temp /10;
			digit++;
		}
		int s = n;
		
		
		while(n>0) {
			int l = n%10;
			
			sum += Math.pow(l,digit);
			n = n/10;
		}
		
		
		if(sum==s) {
			System.out.print("this is armstrong ");
		}else {
			System.out.print("not a armstrong number");
		}
	}

}
