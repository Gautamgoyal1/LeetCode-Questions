class Solution {
    public boolean check(int node , int prev , int[][] graph , int[] color){
        color[node] = prev;
        for(int adjNode : graph[node]){
            if(color[adjNode] == -1){
                if(check(adjNode,1-prev,graph,color) == false) return false;
            }
            else if(color[adjNode] == prev) return false;
        }
        return true;
    }
    public boolean isBipartite(int[][] graph) {
        int V = graph.length;
        int[] color = new int[V];
        for(int i=0 ; i<V ; i++){
            color[i] = -1;
        }
        for(int i=0 ; i<V ; i++){
            if(color[i] == -1){
                if(check(i,0,graph,color) == false) return false;
            }
        }
        return true;
    }
}