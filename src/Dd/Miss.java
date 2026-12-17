package Dd;

public class Miss {

    public static void main(String[] args) {

        int[] arr = {0,3,4,2,5};

        int i = 0;
        
        while(i<arr.length) {
        	int ct = arr[i];
        	if(arr[i]<arr.length && arr[i]!=arr[ct]) {
        		int temp = arr[i];
        		arr[i]  = arr[ct];
        		arr[ct] = temp;
        		
        	}else {
        		i++;
        	}
        }
        for(int j=0; j<arr.length;j++) {
        	if(arr[j] != j) {
        		System.out.print(j);
        	}
        	
        	
        }


    }
}