import java.util.*;
public class SnallestWord {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String m = scan.nextLine();
		String s = "";
		for(int i=0; i<m.length();i++) {
			char mk = m.charAt(i);
			if(s.indexOf(mk)==-1) {
				s += m.charAt(i);
			}
			
		}
		System.out.print(s);
	}

}
