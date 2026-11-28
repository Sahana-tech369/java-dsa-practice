class Main {
    static void dfs(int node, boolean[] visited, int[][] graph) {
        visited[node] = true;
        System.out.print(node + " ");

        for (int i = 0; i < graph[node].length; i++) {
            int next = graph[node][i];

            if (!visited[next])
                dfs(next, visited, graph);
        }
    }

    public static void main(String[] args) {
        int[][] graph = {{1, 2}, {0, 3, 4}, {0}, {1}, {1}};
        boolean[] visited = new boolean[5];

        dfs(0, visited, graph);
    }
}
