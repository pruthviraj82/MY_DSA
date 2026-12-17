import java.util.*;

public class Day1 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String s = "Whatsapp";
        char arr[] = s.toCharArray();
        HashMap<Character,Integer> hs = new HashMap<Character,Integer>();
        for(int i = 0; i<s.length();i++) {
        	if(hs.containsKey(s.charAt(i))) {
        		int m = hs.get(s.charAt(i));
        		hs.put(s.charAt(i), m+1);
        	}else {
        		hs.put(s.charAt(i), 1);
        	}
        }
        for(Map.Entry<Character,Integer> yu :hs.entrySet()) {
        	if(yu.getValue()>1) {
        	System.out.println(yu.getKey()+" "+yu.getValue());
        	}
        	
        }
        
        	
        }


        
        
    }
