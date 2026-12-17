package Dd;
import java.util.*;

public class CyclicServer {
	public static void main(String[] args) {
		int [] arr= {2,4,1,3,5};
		int i = 0;
		while(i<arr.length) {
			int correct = arr[i]-1;
			if(arr[i] != arr[correct]) {
				int temp = arr[i];
				arr[i] = arr[correct];
				arr[correct] = temp;
			}else {
				i++;
			}
		}
		for(int h : arr) {
			System.out.print(h+" ");
		}
	}

}
