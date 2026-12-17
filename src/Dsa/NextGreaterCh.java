package Dsa;
import java.util.*;
public class NextGreaterCh {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

        String s = scan.nextLine();
        
      char [] arr = s.toCharArray();
      Stack<Character> st = new Stack();
      char[] result = new char[s.length()];
      for(int i= arr.length-1;i>=0;i--) {
    	  while(!st.isEmpty() && st.peek()<=arr[i]) {
    		  
    		  st.pop();
    	  }
    	  if(!st.isEmpty()) {
    		  result[i] = st.peek();
    		  
    	  }else {
    		  result[i] = '1';
    	  }
    	  
    	  st.push(arr[i]);
    	  
      }
      for(char d : result) {
    	  System.out.print(d);
      }
}

}
