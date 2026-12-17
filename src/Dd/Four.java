package Dd;
import java.util.*;

public class Four {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int [] arr = {1,0,-1,0,-2,2};
		int t  = 0;
		int l =0;
		int r =0;
		int sum = 0;
		Arrays.sort(arr);
		
		List<List<Integer>>  al = new ArrayList();
		for(int i = 0; i<arr.length-3;i++) {
			if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }
			for(int j = i+1;j<arr.length-2;j++) {
				if (j > i + 1 && arr[j] == arr[j - 1]) {
				    continue;
				}
				
				l = j+1;
				r = arr.length-1;
				while(l<r) {
					sum = arr[i]+arr[j]+arr[l]+arr[r];
					if (sum ==0) {
						al.add(Arrays.asList(arr[i],arr[j],arr[l],arr[r]));
						l++;
						r--;
						
						while (l < r && arr[l] == arr[l - 1]) {
	                        l++;
	                    }

	                    // Skip duplicate right values
	                    while (l < r && arr[r] == arr[r + 1]) {
	                        r--;
	                    }
						
					}else if (sum < 0) {

	                    l++;

	                } else {

	                    r--;
	                }
					
					
				}
				
			}
		}
		
		System.out.print(al);
	}

}
