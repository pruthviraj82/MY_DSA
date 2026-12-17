package Dsa;
import java.util.*;

public class Ws2 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
		int k = 3;
		
		Queue<Integer> qq = new LinkedList<Integer>();
		for(int i =0; i<arr.length; i++) {
			if(arr[i]<0) {
				qq.offer(arr[i]);	
				}
			if(i>=k-1) {
				if(qq.isEmpty()) {
					System.out.print("1");
				}else {
					System.out.println(qq.peek());
				}
			
			if(!qq.isEmpty()&& arr[i-k+1] == qq.peek()) {
				qq.poll();
				
			}
			}
		}
	}

}
