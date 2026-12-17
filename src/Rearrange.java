import java.util.*;
public class Rearrange {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5};
		int k = 3%arr.length;
		int [] sr = new int[arr.length];
		int j = 0;
		for(int i  =0; i<arr.length;i++) {
			if(arr[i]>=k) {
				sr[j] = arr[i];
				j++;
				
			}
		}
		for(int i=0; i<arr.length;i++) {
			if(arr[i]<k) {
				sr[j] = arr[i];
				j++;
			}
		}
		for(int i =0; i<sr.length;i++) {
			System.out.print(sr[i]+" ");
		}
	}

}
