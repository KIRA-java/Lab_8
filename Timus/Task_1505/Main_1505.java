package Timus.Task_1505;

import java.util.*;
import java.io.*;

public class Main_1505 {

    static class Pipeline {
        int to, capacity, cost;
        int flow;

        Pipeline(int to, int capacity, int cost) {
            this.to = to;
            this.capacity = capacity;
            this.cost = cost;
            this.flow = 0;
        }
    }

    static List<Pipeline>[] graph;
    static int N;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine().trim());

        graph = new List[N + 1];
        for (int i = 0; i <= N; i++) {
            graph[i] = new ArrayList<>();
        }

        // Парсим входные данные
        for (int i = 1; i <= N; i++) {
            String line = br.readLine().trim();

            if (line.equals(".")) {
                continue;
            }

            // Удаляем точку в конце
            if (line.endsWith(".")) {
                line = line.substring(0, line.length() - 1);
            }

            // Разбиваем по запятым
            String[] quadruples = line.split(",");

            for (String quad : quadruples) {
                quad = quad.trim();
                if (quad.isEmpty()) continue;

                String[] tokens = quad.split("\\s+");
                if (tokens.length != 4) continue;

                try {
                    int a = Integer.parseInt(tokens[0]);
                    int b = Integer.parseInt(tokens[1]);
                    int c = Integer.parseInt(tokens[2]);
                    int d = Integer.parseInt(tokens[3]);

                    Pipeline pipe = new Pipeline(a, b, d);
                    pipe.flow = c;
                    graph[i].add(pipe);
                } catch (NumberFormatException e) {
                    // Пропускаем некорректные строки
                }
            }
        }

        // Находим минимальную стоимость для увеличения потока на 1 млн баррелей
        int totalCost = findMinCostFlow();

        if (totalCost == -1) {
            System.out.println("Impossible");
        } else {
            System.out.println(totalCost);

            // Выводим новые потоки
            for (int i = 1; i < N; i++) {
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < graph[i].size(); j++) {
                    Pipeline pipe = graph[i].get(j);
                    if (j > 0) sb.append(", ");
                    sb.append(pipe.to).append(" ").append(pipe.flow);
                }

                if (sb.length() == 0) {
                    System.out.println(".");
                } else {
                    System.out.println(sb.toString() + ".");
                }
            }
            System.out.println(".");
        }
    }

    static int findMinCostFlow() {
        int totalCost = 0;

        // Ищем путь от узла 1 к узлу N
        for (int iter = 0; iter < 1; iter++) { // Нужно увеличить поток на 1
            int[] dist = new int[N + 1];
            int[] parent = new int[N + 1];
            int[] parentEdgeIdx = new int[N + 1];

            Arrays.fill(dist, Integer.MAX_VALUE);
            dist[1] = 0;
            Arrays.fill(parent, -1);

            // SPFA (Shortest Path Faster Algorithm)
            Queue<Integer> q = new LinkedList<>();
            boolean[] inQueue = new boolean[N + 1];

            q.offer(1);
            inQueue[1] = true;

            while (!q.isEmpty()) {
                int u = q.poll();
                inQueue[u] = false;

                if (dist[u] == Integer.MAX_VALUE) continue;

                // Проверяем все рёбра из u
                for (int j = 0; j < graph[u].size(); j++) {
                    Pipeline pipe = graph[u].get(j);
                    int v = pipe.to;
                    int residual = pipe.capacity - pipe.flow;

                    // Если есть остаточная пропускная способность
                    if (residual > 0) {
                        int newDist = dist[u] + pipe.cost;
                        if (newDist < dist[v]) {
                            dist[v] = newDist;
                            parent[v] = u;
                            parentEdgeIdx[v] = j;

                            if (!inQueue[v]) {
                                q.offer(v);
                                inQueue[v] = true;
                            }
                        }
                    }
                }
            }

            // Если нет пути до N
            if (dist[N] == Integer.MAX_VALUE) {
                return -1;
            }

            // Увеличиваем поток вдоль пути
            int v = N;
            while (v != 1) {
                int u = parent[v];
                int edgeIdx = parentEdgeIdx[v];
                Pipeline pipe = graph[u].get(edgeIdx);

                pipe.flow++;
                totalCost += pipe.cost;
                v = u;
            }
        }

        return totalCost;
    }
}
