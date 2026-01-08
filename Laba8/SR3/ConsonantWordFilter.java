package laba8.SR3;

import java.io.*;

class ConsonantWordFilter {

    /**
     * Проверяет, является ли символ согласной буквой
     */
    public static boolean isConsonant(char c) {
        String vowels = "aeiouAEIOUаеёиоуюяАЕЁИОУЮЯ";
        return Character.isLetter(c) && vowels.indexOf(c) == -1;
    }

    public static void main(String[] args) {
        BufferedReader br = null;
        PrintWriter pw = null;

        try {
            // Создание исходного текстового файла
            File sourceFile = new File("text.txt");
            PrintWriter createFile = new PrintWriter("text.txt");
            createFile.println("Буря мглою небо кроет");
            createFile.println("Вихрь разметал покров");
            createFile.println("Белый снег летит с ветра");
            createFile.flush();
            createFile.close();

            System.out.println("Исходный файл создан: text.txt\n");
            System.out.println("Содержимое исходного файла:");
            System.out.println("================================");

            // Чтение и вывод содержимого исходного файла
            BufferedReader tempBr = new BufferedReader(new FileReader("text.txt"));
            String tempLine;
            while ((tempLine = tempBr.readLine()) != null) {
                System.out.println(tempLine);
            }
            tempBr.close();

            System.out.println("================================\n");

            // Чтение из исходного файла с фильтрацией
            br = new BufferedReader(new FileReader("text.txt"));
            pw = new PrintWriter("result.txt");

            String s;
            int lineNum = 0;

            System.out.println("Обработка файла...\n");

            while ((s = br.readLine()) != null) {
                lineNum++;
                String[] words = s.split("\\s+");
                int consonantCount = 0;

                StringBuilder result = new StringBuilder();

                // Проверка каждого слова
                for (String word : words) {
                    if (!word.isEmpty() && isConsonant(word.charAt(0))) {
                        result.append(word).append(" ");
                        consonantCount++;
                    }
                }

                // Запись результата в файл, если найдены подходящие слова
                if (consonantCount > 0) {
                    String output = "Строка " + lineNum + " (" + consonantCount + " слов): " + result.toString().trim();
                    pw.println(output);
                    System.out.println(output);
                } else {
                    String output = "Строка " + lineNum + " (" + consonantCount + " слов): нет слов на согласные";
                    System.out.println(output);
                }
            }

            System.out.println("\nРезультирующий файл создан: result.txt");

        } catch (IOException e) {
            System.out.println("Ошибка: " + e);
        } finally {
            try {
                if (br != null) br.close();
                if (pw != null) {
                    pw.flush();
                    pw.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
