import java.util.Scanner;

public class DAY3 {
	public static void main(String[] args) {
		//kadens algorithm 
		Scanner scan = new Scanner(System.in);
		
		
		int [] arr = {1,2,3,4,5};
		int cur = arr[0];
		int best = arr[0];
		int start = 0;
		int tempstart = 0;
		int end = 0;
		for(int i = 1; i<arr.length; i++) {
			if(arr[i]>cur+arr[i]) {
				cur = arr[i];
				tempstart = i;
			}else {
				cur += arr[i];
			}
			if(cur>best) {
				best = cur;
				start = tempstart;
				end = i;
			}
		}
		for(int i = start; i<= end; i++) {
			System.out.print(arr[i]+" ");
			
		}
		System.out.print(": "+ best);
		
	}

}
