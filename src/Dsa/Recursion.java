package Dsa;

import java.util.*;


class Recursion {
    static int maxSum(int[] arr, int i) {

        // crossed the array
        if (i >= arr.length) {
            return 0;
        }

        // Take current element
        int take = arr[i] + maxSum(arr, i + 2);

        // Don't take current element
        int skip = maxSum(arr, i + 1);

        return Math.max(take, skip);
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = scan.nextInt();
        }

        int ans = maxSum(arr, 0);

        System.out.println(ans);
    }
}