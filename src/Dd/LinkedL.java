package Dd;
import java.util.*;

public class LinkedL {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		LinkedList<Integer> ll = new LinkedList();
		
		for(int i =0; i<n;i++) {
			ll.add(scan.nextInt());
		}
		Collections.sort(ll,(a,b)->b-a);
		
		for(int jk:ll) {
			System.out.print(jk+" ");
		}
	}

}
