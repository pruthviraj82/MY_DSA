public class Day2 {
    public static void main(String[] args) {
        
        

        int[] arr = {1, 1, 2, 3, 3, 4};
        int l = 0;
        
        for(int r=1; r<arr.length;r++) {
        	if(arr[l]==arr[r]) {
        		
        	}else {
        		l++;
        		arr[l]= arr[r];
        	}
        }
        for(int i=0; i<=l;i++) {
        	System.out.print(arr[i]+" ");
        }

       
    }
}