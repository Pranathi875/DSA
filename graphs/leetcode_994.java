class Solution {
    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        Queue<int[]>q=new LinkedList<>();
        int fresh=0;
        for(int i=0;i<n;i++){
          for(int j=0;j<m;j++){
             if(grid[i][j]==2){
                q.add(new int[]{i,j});
             }
             else if(grid[i][j]==1){
                fresh++;
             }
          }
        }
        int time=0;
        int []delRow={-1,0,1,0};
        int []delCol={0,1,0,-1};
        while(!q.isEmpty()&&fresh>0){
            int size=q.size();
            time++;
            for(int i=0;i<size;i++){
                int []curr=q.poll();
                int row=curr[0];
                int col=curr[1];
                for(int d=0;d<4;d++){
                    int nRow=row+delRow[d];
                    int nCol=col+delCol[d];
                    if(nRow>=0&&nRow<n&&nCol>=0&&nCol<m&&grid[nRow][nCol]==1){
                        grid[nRow][nCol]=2;
                        fresh--;
                        q.add(new int[]{nRow,nCol});
                    }
                }
            }
        }
        if(fresh==0){
            return time;
        }
        return -1;
    }
}
