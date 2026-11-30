class Solution {

    public boolean hascycle(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited, boolean[] paths) {
        visited[node] = true;
        paths[node] = true;

        for (int n : adj.get(node)) {
            if (!visited[n]) {
                if (hascycle(n, adj, visited, paths))
                    return true;
            } else if (paths[n])
                return true;
        }
        paths[node] = false;
        
        return false;
    }

    public void dfs(int node, ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> ans, boolean[] visited) {

        visited[node] = true;
        for (int c : adj.get(node)) {
            if (!visited[c]) {
                dfs(c, adj, ans, visited);
            }
        }
        ans.add(node);

    }

    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int v = adj.size();
        boolean[] visited = new boolean[v];
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            if (!visited[i]) {
                dfs(i, adj, ans, visited);
            }
        }
        Collections.reverse(ans);
        return ans;

    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
         int arr[] = new int[numCourses];
         int in = 0;
        //  if(prerequisites.length == 0)return arr;
        //  int arr[] = new int[numCourses];
        //  int in = 0;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0 ; i <numCourses; i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < prerequisites.length; i++){
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];

            adj.get(v).add(u);
        }
       
        boolean visited[] =new boolean[numCourses];
        boolean paths[] = new boolean[numCourses];

        for(int i = 0; i < numCourses; i++){
            if(!visited[i]){
                if(hascycle(i,adj,visited,paths)){

                    return new int[0];
                }
            }

    }
    
    
    for(int x: topoSort(adj)){

        arr[in++] = x;}

    
 return arr;
}
}