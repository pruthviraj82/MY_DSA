package accentur;
import java.util.*;
public class TwoD {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int[] arr = new int[n];
		for(int i=0; i<arr.length;i++) {
			arr[i] = scan .nextInt();
		}
		HashMap<Integer,Integer> hm = new HashMap<>();
		
		int len =0;
		int maxLen =0;
		int left =0;
		int c =0;
		for(int right=0;right <arr.length;right++) {
			
			hm.put(arr[right],hm.getOrDefault(arr[right],0)+1);
			while(hm.size()>2) {
				hm.put(arr[left],hm.get(arr[left])-1);
				if(hm.get(arr[left])==0) {
					hm.remove(arr[left]);
					
					
				}
				left++;
			}
			len = right-left+1;
			if(len>maxLen) {
				maxLen = len;
				c= left;
			}
			
			
		}
		System.out.println(maxLen);
		for(int i= c;i<c+maxLen;i++) {
			System.out.print(arr[i]);
		}
	}

}
