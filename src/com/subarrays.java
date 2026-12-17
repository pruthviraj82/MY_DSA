package com;


import java.util.*;

public class subarrays {

    static boolean isPrime(int n) {
        if(n <= 1) return false;

        for(int i = 2; i * i <= n; i++) {
            if(n % i == 0) return false;
        }

        return true;
    }

    public static void main(String[] args) {

        String s = "ab@c!d*";

        // generate substrings in increasing length order
        for(int len = 1; len <= s.length(); len++) {

            for(int i = 0; i <= s.length() - len; i++) {

                String sub = s.substring(i, i + len);

                int count = 0;

                for(int k = 0; k < sub.length(); k++) {
                    char ch = sub.charAt(k);

                    if(!Character.isLetterOrDigit(ch)) {
                        count++;
                    }
                }

                if(isPrime(count)) {
                    System.out.println(sub);
                }
            }
        }
    }
}