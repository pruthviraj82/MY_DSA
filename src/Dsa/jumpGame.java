package Dsa;
import java.util.*;

public class jumpGame {
	public static void main(String[] args) {
		int[] arr = {2, 3, 1, 1, 4};

        int farthest = 0;
        
        for(int i =0; i<arr.length;i++) {
        	
        	if(i>farthest) {
        		System.out.print("failed");
        		return;
        	}
        	farthest = Math.max(farthest, i+arr[i]);
        	
        	if(farthest>=arr.length-1) {
        		System.out.print(i + " its the element to reaches ");
        		return;
        	}
        }
	}

}
