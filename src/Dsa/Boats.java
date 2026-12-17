package Dsa;
import java.util.*;

public class Boats {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int[] people = {3,5,3,4};
		int limit = scan.nextInt();
		
		Arrays.sort(people);
		int left = 0;
		int right = people.length;
		int boat = 0;
		while(left <= right) {
			if(people[left] +people[right] <= limit ) {
				left++;
				right--;
			}else {
				right--;
			}
			boat++;
		}
		System.out.print(boat);
		
		
	}

}
