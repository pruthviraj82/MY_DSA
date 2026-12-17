package Dd;
import java.util.*;

public class Pali {
	public static void main(String[] args) {
		Scanner scan  = new Scanner(System.in);
		
		String s = scan.nextLine().toLowerCase().replaceAll("[^a-z0-9]","");
		
		boolean found = false;
		
		int i = 0;
		int j = s.length()-1;
		while (i<=j) {
			if(s.charAt(i)!=s.charAt(j)) {
				System.out.print(false);
				found = true;
				return;
				
			}
			i++;
			j--;
		}
		if(!found) {
			System.out.print("true");
		}
	}

}
