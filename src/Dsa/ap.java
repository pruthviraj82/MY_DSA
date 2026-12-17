
package Dsa;

public class ap {
    public static void main(String[] args) {

        int[] arr = {2, 3, 4, 8, 9, 10};

        int start = 0;

        for (int i = 1; i <= arr.length; i++) {

            if (i == arr.length || arr[i] != arr[i - 1] + 1) {

                for (int j = start; j < i; j++) {
                    System.out.print(arr[j] + " ");
                }
                System.out.println();

                start = i;
            }
        }
    }
}