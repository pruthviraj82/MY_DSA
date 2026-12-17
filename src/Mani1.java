import java.util.*;
public class Mani1 {
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		String s1 = scan.nextLine();
		int n = s1.length();
		String sorted = "";
		for(int i=0; i<n;i++) {
			char mr = s1.charAt(i);
			if(!(mr>='0'&&mr<'9')) {
				sorted += mr;
			}
		}
		
		for(int i=0; i<n;i++) {
			char sw = s1.charAt(i);
			if(sw>='1'&&sw<='9') {
				sorted += sw;
				
			}
		}
		System.out.print(sorted);
		
		
		
	}

}
