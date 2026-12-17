import java.util.Scanner;

public class Palindrome {
	
	
	
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		boolean batuk = true;
		
		String m = scan.nextLine();
		char[] kl = m.toCharArray();
		int i = 0 , j= kl.length-1;
		while (i<j) {
			if(kl[i] !=kl[j]) {
				
				batuk = false;
				
				
			}
			i++;
			j--;
			
			
			
		}
		if(batuk) {
			System.out.print(m+" "+"palindrome.");
		}else {
			System.out.print("not a palindrome.");
		}
		
		
	}
	

}
