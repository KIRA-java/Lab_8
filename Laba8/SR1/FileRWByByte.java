package laba8.SR1;

import java.io.*;

class FileRWByByte {
    public static void main(String[] args) throws IOException {
        Reader in = null;
        Writer out = null;

        try {
            // Используем путь в проекте
            String inputPath = "input.txt";
            String outputPath = "output.txt";

            // Создание исходного файла с содержимым
            File sourceFile = new File(inputPath);
            PrintWriter createFile = new PrintWriter(sourceFile);
            createFile.println("Hello World!");
            createFile.println("This is test file.");
            createFile.flush();
            createFile.close();

            System.out.println("Исходный файл создан: " + sourceFile.getAbsolutePath() + "\n");

            // Чтение из исходного файла
            in = new FileReader(inputPath);
            out = new FileWriter(outputPath, false);

            int oneByte;
            int charCount = 0;

            System.out.println("Копирование содержимого...\n");

            while ((oneByte = in.read()) != -1) {
                out.write((char) oneByte);
                System.out.print((char) oneByte);
                charCount++;
            }

            System.out.println("\n\nВсего прочитано и записано символов: " + charCount);
            System.out.println("Результирующий файл создан: " + new File(outputPath).getAbsolutePath());

        } catch (IOException e) {
            System.out.println("Ошибка!!!!");
            e.printStackTrace();
        } finally {
            if (in != null) in.close();
            if (out != null) out.close();
        }
    }
}
