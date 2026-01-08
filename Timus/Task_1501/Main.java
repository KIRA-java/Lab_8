package Timus.Task_1501;

import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        String pile1 = scanner.next();
        String pile2 = scanner.next();

        String result = solve(pile1, pile2);

        if (result != null) {
            System.out.println(result);
        } else {
            System.out.println("Impossible");
        }

        scanner.close();
    }

    static String solve(String pile1, String pile2) {
        String result = dfs(pile1, pile2, 0, 0, "");
        return result;
    }

    static String dfs(String p1, String p2, int red, int black, String path) {
        // Проверяем условие: разница не более 1
        if (Math.abs(red - black) > 1) {
            return null;
        }

        if (p1.isEmpty() && p2.isEmpty()) {
            return path;
        }

        // Пробуем взять из первой колоды
        if (!p1.isEmpty()) {
            char card = p1.charAt(0);
            String newP1 = p1.substring(1);
            int newRed = red;
            int newBlack = black;

            if (card == '1') {
                newRed++;
            } else {
                newBlack++;
            }

            String result = dfs(newP1, p2, newRed, newBlack, path + "1");
            if (result != null) {
                return result;
            }
        }

        // Пробуем взять из второй колоды
        if (!p2.isEmpty()) {
            char card = p2.charAt(0);
            String newP2 = p2.substring(1);
            int newRed = red;
            int newBlack = black;

            if (card == '1') {
                newRed++;
            } else {
                newBlack++;
            }

            String result = dfs(p1, newP2, newRed, newBlack, path + "2");
            if (result != null) {
                return result;
            }
        }

        return null;
    }
}
