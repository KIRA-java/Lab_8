package Timus.Task_1506;

import java.util.Scanner;

class Main_1506 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        // Вычисляем высоту (количество строк)
        int height = (n + k - 1) / k; // Округляем вверх

        // Выводим по строкам
        for (int row = 0; row < height; row++) {
            StringBuilder line = new StringBuilder();
            for (int col = 0; col < k; col++) {
                int index = col * height + row;
                if (index < n) {
                    line.append(String.format("%4d", numbers[index]));
                }
            }
            // Удаляем trailing пробелы в конце строки
            String output = line.toString().trim();
            if (!output.isEmpty()) {
                System.out.println(output);
            }
        }

        scanner.close();
    }
}
