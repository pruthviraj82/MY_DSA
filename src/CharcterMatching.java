import java.util.*;
public class CharcterMatching {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s1 = scan.nextLine();
		String s2 = scan.nextLine();
		int i=0;
		int j=0;
		
		while(i<s1.length()&&j<s2.length()) {
			if(s1.charAt(i)==s2.charAt(j)) {
				j++;
			}
			i++;
			
		}
		if(j==s2.length()) {
			System.out.print("YES");
		}else {
			System.out.print("No");
		}
	}

}
