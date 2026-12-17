import java.util.*;
public class Substring {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String k1  = scan.nextLine();
		String k2 = scan.nextLine();
		int count = 0;
		for(int i=0; i<=k1.length()-k2.length();i++) {
			if((k1.substring(i,i+k2.length())).equals(k2)) {
				count++;
				
				
			}
			
		}
		System.out.print(count);
	}

}
