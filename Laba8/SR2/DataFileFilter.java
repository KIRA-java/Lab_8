package laba8.SR2;

import java.io.*;

class DataFileFilter {
    public static void main(String[] args) {
        DataOutputStream writer = null;
        DataInputStream reader = null;
        PrintWriter output = null;

        try {
            // Создание исходного файла с данными
            File inputFile = new File("data.bin");
            writer = new DataOutputStream(new FileOutputStream(inputFile));

            // Запись 2 строк UTF-8
            writer.writeUTF("First String");
            writer.writeUTF("Second String");

            // Запись 5 чисел double
            double[] numbers = {-5.5, 10.2, -3.3, 15.7, -8.1};
            for (double num : numbers) {
                writer.writeDouble(num);
            }

            writer.flush();
            writer.close();

            System.out.println("Исходный файл создан.");
            System.out.println("\nЧтение и фильтрация данных...\n");

            // Чтение из исходного файла
            reader = new DataInputStream(new FileInputStream(inputFile));
            output = new PrintWriter("filtered.txt");

            // Чтение двух строк
            String str1 = reader.readUTF();
            String str2 = reader.readUTF();

            System.out.println("Первая строка: " + str1);
            System.out.println("Вторая строка: " + str2);

            // Запись второй строки в результирующий файл
            output.println("Вторая строка: " + str2);

            // Чтение чисел и фильтрация
            System.out.println("\nПоложительные числа:");
            output.println("\nПоложительные числа из файла:");

            int positiveCount = 0;
            try {
                while (true) {
                    double num = reader.readDouble();
                    System.out.println("Прочитано число: " + num);

                    if (num > 0) {
                        System.out.println("  -> Положительное, записано в файл");
                        output.println(num);
                        positiveCount++;
                    } else {
                        System.out.println("  -> Отрицательное, пропущено");
                    }
                }
            } catch (EOFException e) {}

            System.out.println("\nВсего положительных чисел: " + positiveCount);
            output.println("\nВсего положительных чисел: " + positiveCount);

        } catch (IOException e) {
            System.out.println("Ошибка: " + e);
        } finally {
            try {
                if (reader != null) reader.close();
                if (output != null) {
                    output.flush();
                    output.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
