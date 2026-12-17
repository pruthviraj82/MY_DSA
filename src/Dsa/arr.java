
package Dsa;
import java.util.*;

public class arr {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int m = scan.nextInt();

        int[] arr = new int[n + m];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = scan.nextInt();
        }

        if (arr.length == 0) {
            System.out.println("Array is empty");
            return;
        }

        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max)
                max = arr[i];

            if (arr[i] < min)
                min = arr[i];
        }

        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
}
