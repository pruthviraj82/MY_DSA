package accentur;
import java.util.*;

public class Dupl {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }

        int l = 0;

        for (int r = 0; r < n; r++) {

            if (arr[r] != 0) {

                int temp = arr[l];
                arr[l] = arr[r];
                arr[r] = temp;

                l++;
            }
        }

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}