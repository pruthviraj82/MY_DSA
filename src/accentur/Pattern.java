package accentur;
import java.util.*;
public class Pattern {
	public static void main(String[] args) {
		Scanner scan  = new Scanner(System.in);
		String s1 = scan.nextLine();
		int count = 0;
		for(int i=0;  i<s1.length();i++) {
			for(int j=0;j<s1.length();j++) {
				if(i==j) {
					System.out.print(s1.charAt(i));
				}else {
					System.out.print(" ");
				}
			}
			System.out.println();
			
		}
	}

}
