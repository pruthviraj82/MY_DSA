package Dsa;
import java.util.*;

class Solution {
    public String removeKdigits(String num, int k) {
        StringBuilder sb = new StringBuilder();

        for (char ch : num.toCharArray()) {

            // pop while previous digit is bigger than current
            while (k > 0 && sb.length() > 0 && sb.charAt(sb.length() - 1) > ch) {
                sb.deleteCharAt(sb.length() - 1);
                k--;
            }
            sb.append(ch);
        }

        // if k is still left, remove digits from the end
        sb.setLength(sb.length() - k);

        // strip leading zeros
        int start = 0;
        while (start < sb.length() && sb.charAt(start) == '0') {
            start++;
        }

        String ans = sb.substring(start);
        return ans.isEmpty() ? "0" : ans;
    }
}

public class Sndkn {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String num = scan.nextLine();
		int k = scan.nextInt();
		Solution s = new Solution();
		System.out.print(s.removeKdigits(num,k));
	}

}
