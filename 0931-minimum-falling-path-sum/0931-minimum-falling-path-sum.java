class Solution {
    int f(int r, int c, int dp[][], int a[][])
    {
        if(c<0 || c>=a[0].length) return (int)1e9;
        if(r==0) return a[0][c];
        if(dp[r][c]!=-1) return dp[r][c];
        int top = a[r][c] + f(r-1, c, dp, a);
        int tl = a[r][c]+f(r-1, c-1, dp, a);
        int tr = a[r][c]+f(r-1, c+1, dp, a);
        
        return dp[r][c] = Math.min(top, Math.min(tr, tl));
        
    }
    public int minFallingPathSum(int[][] a) {
        int n = a.length;
        int m = a[0].length;
        int dp[][] = new int[n][m];
        for(int i=0 ; i<m ; i++) dp[0][i] = a[0][i];
        for(int r=1 ; r<n ; r++)
        {
            for(int c=0 ; c<m ; c++)
            {
                int top = a[r][c] + dp[r-1][c];

                int tl = (int)1e9;
                if(c>0)
                tl = a[r][c] + dp[r-1][c-1];

                int tr = (int)1e9;
                if(c<m-1)
                tr = a[r][c] + dp[r-1][c+1];
                
                dp[r][c] = Math.min(top, Math.min(tr, tl));
            }
        }
        int min = (int)1e9;
        for(int i=0 ; i<m ; i++)
        {
            min = Math.min(min, dp[n-1][i]);
        }
        return min;
    }
}