class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] vis = new int[n][m];
        Queue<int[]> q = new LinkedList<>();
        for(int i=0 ; i<n ; i++){
            for(int j=0 ; j<m ; j++){
                if(grid[i][j] == 2){
                    q.offer(new int[]{i,j,0});
                    vis[i][j] = 1;
                }
            }
        }
        int maxi = 0;
        int[] delrow = {-1,0,1,0};
        int[] delcol = {0,1,0,-1};
        while(!q.isEmpty()){
            int[] arr = q.poll();
            int row = arr[0];
            int col = arr[1];
            int value = arr[2];
            maxi = Math.max(maxi,value);
            for(int i=0 ; i<4 ; i++){
                int nrow = row + delrow[i];
                int ncol = col + delcol[i];
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && grid[nrow][ncol] == 1 && vis[nrow][ncol] == 0){
                    q.offer(new int[]{nrow,ncol,value+1});
                    vis[nrow][ncol] = 1;
                }
            }
        }
        for(int i=0 ; i<n ; i++){
            for(int j=0 ; j<m ; j++){
                if(grid[i][j] == 1 && vis[i][j] == 0) maxi = -1;
            }
        }
        return maxi;
    }
}