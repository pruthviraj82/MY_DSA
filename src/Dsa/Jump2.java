
package Dsa;

public class Jump2 {

    public static void main(String[] args) {

        int[] arr = {3, 2, 1, 1, 4};
        int farthest =0; 
        int jump =0;
        int currentEnd =0;
        
        
        for(int i =0;i<arr.length;i++) {
        	if(i>farthest) {
        		System.out.print(-1);
        		return;
        	}
        	farthest = Math.max(farthest, i+arr[i]);
        	if(i==currentEnd) {
        		if(farthest==currentEnd) {
        			System.out.print(-1);
        			return;
        		}
        		jump++;
        		currentEnd = farthest;
        	}
        	
        	

        
            
        }
        System.out.print(jump+" "+"farthest jump it takes");

    }
    
}
