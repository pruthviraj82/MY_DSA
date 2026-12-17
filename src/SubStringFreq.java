import java .util.*;
public class SubStringFreq {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s1 = scan.nextLine();
		String  s2 = scan.nextLine();
		int m = s2.length();
		int count =0;
		for(int i =0; i<=s1.length()-s2.length();i++) {
			if(s1.substring(i,m+i).equals(s2)) {
				count++;
			}
			
		}
		System.out.print(count);
	}

}
