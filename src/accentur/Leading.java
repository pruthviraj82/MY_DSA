package accentur;
import java.util.*;
public class Leading {

    public static void main(String[] args) {

        String s = "TAPACADEMY";

        for (int i = 0; i < s.length(); i++) {

            char ans = Character.MAX_VALUE;

            for (int j = i + 1; j < s.length(); j++) {

                if (s.charAt(j) > s.charAt(i) && s.charAt(j) < ans) {
                    ans = s.charAt(j);
                }
            }

            if (ans == Character.MAX_VALUE) {
                System.out.println(s.charAt(i) + " -> -1");
            } else {
                System.out.println(s.charAt(i) + " -> " + ans);
            }
        }
    }
}