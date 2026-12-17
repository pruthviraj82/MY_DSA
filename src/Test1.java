import java.util.*;
public class Test1 {
	
	
	
	public static void main(String[] args) {
		int[] arr = {1,2,3,3,4,4,4,5};
		int n = arr.length;
		int ar = arr[0];
		int count =1;
		for(int i=1;i<arr.length;i++) {
			if(arr[i]==arr[i-1]) {
				count++;
			}else {
				System.out.println(ar+" "+count);
				count = 1;
				ar = arr[i];
			}
			
				
				
			
		}
		if(arr[n-1]!=arr[n-2]) {
			System.out.print(arr[n-1]+" "+count);
		}
  	}

}
