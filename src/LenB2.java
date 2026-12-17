import java.util.Arrays;
import java.util.Scanner;
public class LenB2 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int n = scan.nextInt();
		scan.nextLine();
		String[]arr = new String[n];
		for(int i=0; i<arr.length; i++) {
			arr[i] = scan.nextLine();
		}
		Arrays.sort(arr,(a,b)->{ 
			
			if(a.length()!=b.length()) {
			return b.length()-a.length();
			}
			return b.compareTo(a);
			
			
			
		});
		
		
		for(String str :arr) {
			System.out.println(str);
			break;
		}
		
		
		
	}

}
