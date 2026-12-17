import java.util.Scanner;

public class Ft{

    // Check whether a number is prime
    static boolean isPrime(int n) {
        if (n <= 1)
            return false;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    // Check whether a character is special
    static boolean isSpecial(char ch) {
        return !Character.isLetterOrDigit(ch);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n = s.length();

        // Generate substrings by increasing length
        for (int len = 1; len <= n; len++) {

            for (int i = 0; i <= n - len; i++) {
               
                int specialCount = 0;

                // Count special characters
                for(int j=i;j<i+len;j++) {
                    if (isSpecial(s.charAt(j))) {
                        specialCount++;
                    }
                }

                // Print if count is prime
                if (isPrime(specialCount)) {
                    System.out.println(s.substring(i,i+len));
                }
               
            }
        }

        sc.close();
    }
}