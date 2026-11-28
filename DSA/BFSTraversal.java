import java.util.*;

class Main {
    public static void main(String[] args) {
        int[][] graph = {{1, 2}, {0, 3, 4}, {0}, {1}, {1}};
        boolean[] visited = new boolean[5];

        Queue<Integer> q = new LinkedList<>();

        q.offer(0);
        visited[0] = true;

        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");

            for (int i = 0; i < graph[node].length; i++) {
                int next = graph[node][i];

                if (!visited[next]) {
                    visited[next] = true;
                    q.offer(next);
                }
            }
        }
    }
}
