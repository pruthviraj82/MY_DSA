package Dsa;

import java.util.*;

class smallX {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        int M = sc.nextInt();

        HashSet<Integer> set = new HashSet<>();

        int minX = Integer.MAX_VALUE;
        int minY = -1;

        for (int x : arr) {

            int y = M - x;

            if (set.contains(y)) {

                if (x < minX) {
                    minX = x;
                    minY = y;
                }
            }

            set.add(x);
        }

        System.out.println(minX + " " + minY);
    }
}