class Solution {

      public boolean bfs(int start,ArrayList<ArrayList<Integer>> adj,int[] color){

        Queue<Integer> q = new LinkedList<>();
        color[start] = 0;
        q.add(start);
        while(!q.isEmpty()){
            int curr = q.poll();
            for(int i : adj.get(curr)){
                if(color[i] != -1){
                    
                    if(color[i] == color[curr]){
                        return false;
                    }
                }
                else{
                    q.add(i);
                     if(color[curr] == 0){
                         color[i] = 1;
                     }
                     else{
                         color[i] = 0;
                     }
                }
            }
        }
        return true;
        
    }
    public boolean isBipartite(int[][] graph) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i< graph.length; i++){
               adj.add(new ArrayList<>());
        }
        for(int i = 0; i < graph.length; i++){
            for(int j = 0; j < graph[i].length; j++){
                adj.get(i).add(graph[i][j]);
            }
        }

        int v = adj.size();
        int color[] = new int[v];
        Arrays.fill(color,-1);
        
        for(int i= 0; i < v; i++){
            if(color[i] == -1){
                if(!bfs(i,adj,color)){
                    return false;
                }
            }
        }
       
        
        return true;
    }
}