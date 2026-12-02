class Solution {

    public void dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[node] = true;
        for (int x : adj.get(node)) {
            if (!visited[x]) {
                dfs(x, adj, visited);
            }
        }
    }

    public int numIslands(char[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;
        int totalNodes = rows * cols;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < totalNodes; i++) {
            adj.add(new ArrayList<>());
        }

        int[] dr = { -1, 1, 0, 0 };
        int[] dc = { 0, 0, -1, 1 };
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    int u = r * cols + c;
                    for (int d = 0; d < 4; d++) {
                        int nr = r + dr[d];
                        int nc = c + dc[d];
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
                            int v = nr * cols + nc;
                            adj.get(u).add(v);
                        }
                    }
                }
            }
        }
    int island = 0;
        boolean[] visited = new boolean[totalNodes];
        for (int i = 0; i < totalNodes; i++) {
            if (!visited[i]) {
                int r = i / cols;
                int c = i % cols;
                if (grid[r][c] == '1') {
                    island++;
                }
                dfs(i, adj, visited);
            }
        }

        return island;
    }
}