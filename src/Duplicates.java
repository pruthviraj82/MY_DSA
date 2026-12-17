import java.util.Scanner;

public class Duplicates {
	public static void main(String[] args) {
		Scanner scan = new Scanner (System.in);
		
		String m = scan.nextLine();
		String du = "";
		for(int i=0; i<m.length();i++) {
			if(du.indexOf(m.charAt(i))==-1) {
				du += m.charAt(i);
			}
		}
		System.out.print(du);
	}

}
