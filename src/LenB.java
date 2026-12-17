import java.util.*;
public class LenB {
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
			
			
			return a.compareTo(b);
		});
		
		
		for(String str :arr) {
			System.out.println(str);
		}
		
		
		
	}

}
