class Solution {
    public boolean hascycle(int node,ArrayList<ArrayList<Integer>> adj, boolean[] visited,boolean[] paths){
        visited[node] = true;
        paths[node] = true;

        for(int n: adj.get(node)){
            if(!visited[n]){
                if(hascycle(n,adj,visited,paths))return true;
            }
            else if(paths[n])return true;
        }
        paths[node] = false;
        return false;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        if(prerequisites.length == 0)return true;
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

                    return false;
                }
            }

    }
    return true;
        

    }
}