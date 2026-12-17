import java.util.HashMap;
import java.util.Scanner;

public class Day11 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int n = scan.nextInt();
		int[] arr = new int[n];
		for(int i=0; i<arr.length; i++) {
			arr[i] = scan.nextInt();
			
		}
		HashMap<Integer,Integer>ob = new HashMap();
		
		

		
		for(int i =0; i<arr.length; i++) {
			if(ob.containsKey(arr[i])) {
				int mk = ob.get(arr[i]);
				int rk = mk +1;
				ob.put(arr[i], rk);
				
				
			}else {
			ob.put(arr[i], 1);
			}
			
			
			
			
		}
		System.out.print(ob);
		
		
		
		
		
		}
		

}
