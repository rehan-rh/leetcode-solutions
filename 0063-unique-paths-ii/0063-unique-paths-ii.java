class Solution {
    int f(int r, int c, int dp[][], int a[][])
    {
        if(r<0 || c<0) return 0;
        if(a[r][c] == 1) return 0;
        if(r==0 && c==0) return 1;
        if(dp[r][c]!=-1) return dp[r][c];
        int up = f(r-1, c, dp, a);
        int left = f(r, c-1, dp, a);
        return dp[r][c] = up+left;
    }
    public int uniquePathsWithObstacles(int[][] a) {
        int n = a.length;
        int m = a[0].length;
        int dp[][] = new int[n][m];
        // for(int ar[] : dp) Arrays.fill(ar, -1);
        // return f(n-1, m-1, dp, a);
        for(int r=0 ; r<n ; r++)
        {
            for(int c=0 ; c<m ; c++)
            {
                if(a[r][c]==1) dp[r][c] = 0;
                else if(r==0 && c==0) dp[r][c] = 1;
                else
                {
                    int up = 0;
                    if(r>0) up = dp[r-1][c];
                    int left = 0;
                    if(c>0) left = dp[r][c-1];
                    dp[r][c] = up + left;
                }
            }
        }
        return dp[n-1][m-1];
    }
}