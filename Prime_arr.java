package Arrayoperation;

public class Prime_arr {
    public static void main(String[] args) {

        int arr[] = {20, 30, 10, 2, 7, 5, 9};

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            int count = 0;

            if (num <= 1) {
                continue;
            }

            for (int j = 1; j <= num; j++) {
                if (num % j == 0) {
                    count++;
                }
            }

            if (count == 2) {
                System.out.println(num);
            }
        }
    }
}