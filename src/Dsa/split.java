package Dsa;
import java.util.*;

public class split {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.nextLine().trim();
		int count = 1;
		for(int i = 0; i<s.length(); i++) {
			if(s.charAt(i) == ' ' && s.charAt(i-1) != ' ') {
				count++;
			}
		}
		System.out.print(count);
	}

}
