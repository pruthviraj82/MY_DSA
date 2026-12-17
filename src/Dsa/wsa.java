package Dsa;

import java.util.*;

public class wsa {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int[] nums = {1, 1, 2, 1, 1};

        int k = scan.nextInt();

        int count = 0;
        int s = 0;
        int ans = 0;

        for (int i = 0; i < nums.length; i++) {

            // Count odd numbers
            if (nums[i] % 2 != 0) {
                count++;
            }

            // Shrink window if odd count becomes greater than k
            while (count > k) {

                if (nums[s] % 2 != 0) {
                    count--;
                }

                s++;
            }

            // Count valid subarrays
            if (count == k) {
                ans++;
            }
        }

        System.out.println(ans);

        scan.close();
    }
}