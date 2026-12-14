class Solution {
    public int countPyramids(int[][] grid) {
        int m=grid.length,n=grid[0].length;
        int[][] dp=new int[m][n];
        int ans=0;

        for(int i=0;i<n;i++) dp[m-1][i]=grid[m-1][i];
        
        for( int i=m-2;i>=0;i--){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0) dp[i][j]=0;
                else{
                    dp[i][j]=1;
                    if(j>0 && j<n-1) dp[i][j]=Math.min(Math.min(dp[i+1][j-1],dp[i+1][j]),dp[i+1][j+1])+1;
                    ans+=dp[i][j]-1;
                }
            }
        }

        for(int j=0;j<n;j++) dp[0][j]=grid[0][j];

        for(int i=1;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0) dp[i][j]=0;
                else{
                    dp[i][j]=1;
                    if(j>0 && j<n-1) dp[i][j]=1+Math.min(Math.min(dp[i-1][j-1],dp[i-1][j]),dp[i-1][j+1]);
                    ans+=dp[i][j]-1;
                }
            }
        }
        return ans;
    }
}