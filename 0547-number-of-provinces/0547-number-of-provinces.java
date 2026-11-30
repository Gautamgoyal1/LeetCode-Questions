class Solution {
    public void dfs(int ind , ArrayList<ArrayList<Integer>> adj,boolean[] vis){
        vis[ind] = true;
        for(int it : adj.get(ind)){
            if(!vis[it]){
                dfs(it,adj,vis);
            }
        }
    }
    public int findCircleNum(int[][] nums) {
        int n = nums.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0 ; i<n ; i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0 ; i<n ; i++){
            for(int j=0 ; j<n ; j++){
                if(nums[i][j] == 1 && i!=j){
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }
        boolean[] vis = new boolean[n+1];
        int cnt = 0;
        for(int i=0 ; i<n ; i++){
            if(!vis[i]){
                cnt++;
                dfs(i,adj,vis);
            }
        }
        return cnt;
    }
}