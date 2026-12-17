package accentur;
import java.util.*;

public class Primesub {

    // Function to check prime
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Function to check special character
    static boolean isSpecial(char ch) {
        return !Character.isLetterOrDigit(ch);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String s = scan.nextLine();
        int n = s.length();

        // Generate all substrings
        for (int i = s.length()-1; i >=0; i--) {

            int specialCount = 0;

            for (int j = i; j >=0 ; j--) {

                // include current character
                if (isSpecial(s.charAt(j))) {
                    specialCount++;
                }

                // check prime
                if (isPrime(specialCount)) {
                    System.out.println(s.substring(i, j -1 ));
                }
            }
        }
    }
}