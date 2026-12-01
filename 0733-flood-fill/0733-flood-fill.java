class Solution {
    public void dfs(int[][] image,int prev , int color , int row , int col , int[] delRow , int[] delCol){
        image[row][col] = color;
        int n = image.length;
        int m = image[0].length;
        for(int i=0 ; i<4 ; i++){
            int nrow = row + delRow[i];
            int ncol = col + delCol[i];
            if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && image[nrow][ncol] == prev){
                dfs(image,prev,color,nrow,ncol,delRow,delCol);
            }
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int prev = image[sr][sc];
        if(prev == color) return image;
        int[] delRow = {-1,0,1,0};
        int[] delCol = {0,1,0,-1};
        dfs(image,prev,color,sr,sc,delRow,delCol);
        return image;
    }
}