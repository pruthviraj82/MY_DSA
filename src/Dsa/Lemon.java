package Dsa;

public class Lemon {

    public static void main(String[] args) {

        int arr[] = {5, 10, 5, 5, 10, 20};

        int five = 0, ten = 0;
        boolean found = true;

        for (int i = 0; i < arr.length; i++) {

            int bill = arr[i];

            if (bill == 5) {
                five++;
            }

            else if (bill == 10) {

                if (five <= 0) {
                    found = false;
                    break;
                }

                five--;
                ten++;
            }

            else if (bill == 20) {

                // Prefer giving 10 + 5
                if (ten > 0 && five > 0) {
                    ten--;
                    five--;
                }

                // Otherwise give three 5s
                else if (five >= 3) {
                    five = five - 3;
                }

                else {
                    found = false;
                    break;
                }
            }
        }

        System.out.println(found);
    }
}