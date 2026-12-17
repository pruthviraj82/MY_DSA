package Dsa;

public class PivotIndex {

    public static void main(String[] args) {

        int[] arr = {1, 7, 3, 6, 5, 6};
        int total = 0;
       for(int a : arr) {
    	   total += a;
       }
       int left= 0;
       int right = 0;
       for(int i = 0; i<arr.length; i++) {
    	   right = total - left-arr[i];
    	   
    	   if(right == left) {
    		   System.out.print(arr[i]);
    		   
    	   }
    	   left += arr[i];
       }
    }
}