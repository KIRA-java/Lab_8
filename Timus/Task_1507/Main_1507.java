package Timus.Task_1507;

import java.util.Scanner;

class Main_1507 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        int[][] A = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = scanner.nextInt();
            }
        }

        // Вычисляем B = A * A
        int[][] B = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                B[i][j] = 0;
                for (int k = 0; k < n; k++) {
                    B[i][j] += A[i][k] * A[k][j];
                }
            }
        }

        // Проверяем наличие нулей в матрице B
        boolean hasZero = false;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (B[i][j] == 0) {
                    hasZero = true;
                    break;
                }
            }
            if (hasZero) break;
        }

        if (hasZero) {
            System.out.println("No");
        } else {
            System.out.println("Yes");
        }

        scanner.close();
    }
}
