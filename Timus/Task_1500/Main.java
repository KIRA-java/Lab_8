package Timus.Task_1500;

import java.util.*;

class Main {

    static class Edge {
        int to, category;

        Edge(int to, int category) {
            this.to = to;
            this.category = category;
        }
    }

    static class State implements Comparable<State> {
        int node;
        int licenses;
        int count;

        State(int node, int licenses, int count) {
            this.node = node;
            this.licenses = licenses;
            this.count = count;
        }

        @Override
        public int compareTo(State other) {
            if (this.count != other.count) return this.count - other.count;
            return this.licenses - other.licenses;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int K = scanner.nextInt();
        int N = scanner.nextInt();
        int M = scanner.nextInt();

        List<Edge>[] graph = new ArrayList[N];
        for (int i = 0; i < N; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < M; i++) {
            int v1 = scanner.nextInt();
            int v2 = scanner.nextInt();
            int c = scanner.nextInt();

            graph[v1].add(new Edge(v2, c));
            graph[v2].add(new Edge(v1, c));
        }

        Map<Long, Integer> visited = new HashMap<>();
        PriorityQueue<State> pq = new PriorityQueue<>();

        pq.offer(new State(0, 0, 0));
        visited.put(0L, 0);

        int resultLicenses = -1;
        int resultCount = Integer.MAX_VALUE;

        while (!pq.isEmpty()) {
            State current = pq.poll();

            long key = ((long)current.node << 20) | current.licenses;

            if (visited.containsKey(key) && visited.get(key) < current.count) {
                continue;
            }

            if (current.node == 1) {
                if (current.count < resultCount) {
                    resultCount = current.count;
                    resultLicenses = current.licenses;
                }
                continue;
            }

            for (Edge edge : graph[current.node]) {
                int newLicenses = current.licenses | (1 << edge.category);
                int newCount = Integer.bitCount(newLicenses);

                long nextKey = ((long)edge.to << 20) | newLicenses;

                if (!visited.containsKey(nextKey) || visited.get(nextKey) > newCount) {
                    visited.put(nextKey, newCount);
                    pq.offer(new State(edge.to, newLicenses, newCount));
                }
            }
        }

        System.out.println(resultCount);

        List<Integer> categories = new ArrayList<>();
        for (int i = 0; i < K; i++) {
            if ((resultLicenses & (1 << i)) != 0) {
                categories.add(i);
            }
        }

        for (int i = 0; i < categories.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(categories.get(i));
        }
        System.out.println();

        scanner.close();
    }
}
