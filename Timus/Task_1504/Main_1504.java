package Timus.Task_1504;

import java.util.*;

public class Main_1504 {
    static class Cake {
        double x, y;
        int weight;

        Cake(double x, double y, int weight) {
            this.x = x;
            this.y = y;
            this.weight = weight;
        }

        double distance(double px, double py) {
            return Math.sqrt((x - px) * (x - px) + (y - py) * (y - py));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double R = sc.nextDouble();
        int K = sc.nextInt();

        Cake[] cakes = new Cake[K];
        for (int i = 0; i < K; i++) {
            double x = sc.nextDouble();
            double y = sc.nextDouble();
            int weight = sc.nextInt();
            cakes[i] = new Cake(x, y, weight);
        }

        double bestX = 0, bestY = R;
        int bestWeight = 0;

        // Проверяем точки вокруг окружности с шагом
        for (double angle = 0; angle < 2 * Math.PI; angle += 0.001) {
            double px = R * Math.cos(angle);
            double py = R * Math.sin(angle);

            // Находим ближайший кусок к этой точке
            int nearestWeight = 0;
            double minDist = Double.MAX_VALUE;

            for (Cake cake : cakes) {
                double dist = cake.distance(px, py);
                if (dist < minDist) {
                    minDist = dist;
                    nearestWeight = cake.weight;
                } else if (dist == minDist && cake.weight > nearestWeight) {
                    nearestWeight = cake.weight;
                }
            }

            // Обновляем лучший результат
            if (nearestWeight > bestWeight) {
                bestWeight = nearestWeight;
                bestX = px;
                bestY = py;
            }
        }

        System.out.printf("%.7f %.7f\n", bestX, bestY);
    }
}
