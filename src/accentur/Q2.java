package accentur;

import java.util.Arrays;
import java.util.Scanner;

public class Q2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read array size
        int n = sc.nextInt();

        // Create array
        int[] arr = new int[n];

        // Read array elements
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Read K
        int k = sc.nextInt();

        // Sort the array in ascending order
        Arrays.sort(arr);

        // Kth largest element
        for(int i=0; i<arr.length;i++) {
        	System.out.print(arr[i]+" ");
        }
        System.out.println();
        System.out.println(arr[n - k]);
    }
}