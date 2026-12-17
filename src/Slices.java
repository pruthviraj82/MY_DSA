import java.util.*;
public class Slices {
	public static void main(String[] args) {
		Scanner scan  =  new Scanner(System.in);
		String m  = scan.nextLine();
		String[] ml = m.split(" ");
		String concat = "";
		for(int i =0; i<ml.length;i++) {
			concat += ml[i];
		}
		System.out.print(concat);
	}

}
