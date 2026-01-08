package Timus.Task_1510;

import java.util.Scanner;
import java.util.HashMap;

class Main_1510 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        HashMap<Integer, Integer> count = new HashMap<>();
        int maxCount = 0;
        int mostCommon = 0;

        for (int i = 0; i < N; i++) {
            int value = sc.nextInt();

            int currentCount = count.getOrDefault(value, 0) + 1;
            count.put(value, currentCount);

            if (currentCount > maxCount) {
                maxCount = currentCount;
                mostCommon = value;
            }
        }

        System.out.println(mostCommon);

        sc.close();
    }
}
