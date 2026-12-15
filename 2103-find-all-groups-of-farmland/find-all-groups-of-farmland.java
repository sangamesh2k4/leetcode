class Solution {
    public int[][] findFarmland(int[][] land) {
        int m=land.length,n=land[0].length;
        boolean[][] visited=new boolean[m][n];
        List<int[]> list=new ArrayList<>();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1 && !visited[i][j]){
                    int r=i,c=j;
                    while(r+1<m && land[r+1][j]==1) r++;
                    while(c+1<n && land[i][c+1]==1) c++;

                    for(int x=i;x<=r;x++)
                    for(int y=j;y<=c;y++)
                    visited[x][y]=true;
                    list.add(new int[] {i,j,r,c});

                }
            }
        }
        return list.toArray(new int[0][]);
    }
}