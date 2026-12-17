import java.util.*;
public class Palindrom {
	
	
	static boolean isPallindrom(char[] arr , int i,int j){
		
		while(i<j) {
			if(arr[i]!=arr[j]) {
			return false;	
			}
			i++;
			j--;
		}
		return true;
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		String s1 = scan.nextLine();
		char[] arr = s1.toCharArray();
		
		
		for(int i=0; i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				
				if(isPallindrom(arr,i,j)) {
					String sub  = s1.substring(i,j+1);
					
					
					System.out.println(sub);
				}
			
				}
			
		}
	
	
		
		//
		
	}

}
