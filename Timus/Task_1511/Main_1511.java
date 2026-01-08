package Timus.Task_1511;

import java.util.Scanner;

class Main_1511 {
    static String A, B, C;
    static int minPenalty;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        A = sc.next();
        B = sc.next();
        C = sc.next();

        minPenalty = Integer.MAX_VALUE;

        // Пробуем все возможные длины результирующих чисел
        int lenA = A.length();
        int lenB = B.length();
        int lenC = C.length();

        // Максимальная длина результата: max(lenA, lenB) + 1
        int maxLen = Math.max(lenA, lenB) + 1;

        if (lenC > maxLen) {
            System.out.println(-1);
            return;
        }

        // Пробуем все возможные комбинации цифр
        tryAddition(0, 0, 0, 0, 0);

        if (minPenalty == Integer.MAX_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(minPenalty);
        }

        sc.close();
    }

    static void tryAddition(int posA, int posB, int posC, int carry, int penalty) {
        // Если прошли все позиции
        if (posA == A.length() && posB == B.length()) {
            // Проверяем совпадение с C
            if (carry == 0 && posC == C.length()) {
                minPenalty = Math.min(minPenalty, penalty);
            } else if (carry == 1 && posC == C.length() - 1) {
                // Последний carry должен совпадать с первой цифрой C
                if (C.charAt(0) == '1') {
                    minPenalty = Math.min(minPenalty, penalty);
                } else {
                    int costC = Math.abs(C.charAt(0) - '1');
                    minPenalty = Math.min(minPenalty, penalty + costC);
                }
            }
            return;
        }

        if (posC > C.length()) return; // Слишком много цифр

        int digitA = posA < A.length() ? A.charAt(A.length() - 1 - posA) - '0' : 0;
        int digitB = posB < B.length() ? B.charAt(B.length() - 1 - posB) - '0' : 0;

        // Пробуем изменять digitA
        for (int newA = 0; newA <= 9; newA++) {
            if (posA == 0 && A.length() > 1 && newA == 0) continue; // Первую цифру не меняем на 0
            int costA = Math.abs(digitA - newA);

            // Пробуем изменять digitB
            for (int newB = 0; newB <= 9; newB++) {
                if (posB == 0 && B.length() > 1 && newB == 0) continue;
                int costB = Math.abs(digitB - newB);

                int sum = newA + newB + carry;
                int resultDigit = sum % 10;
                int newCarry = sum / 10;

                // Пробуем изменять digitC
                int digitC = posC < C.length() ? C.charAt(C.length() - 1 - posC) - '0' : -1;

                if (digitC != -1) {
                    for (int newC = 0; newC <= 9; newC++) {
                        if (posC == C.length() - 1 && C.length() > 1 && newC == 0) continue;

                        if (newC == resultDigit) {
                            int costC = Math.abs(digitC - newC);
                            tryAddition(posA + 1, posB + 1, posC + 1, newCarry,
                                    penalty + costA + costB + costC);
                        }
                    }
                }
            }
        }
    }
}
