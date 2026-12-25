class Solution {
    int f(int ind, int dp[])
    {
        if(ind<=2) return ind;
        if(dp[ind]!=-1) return dp[ind];
        int l = f(ind-1, dp);
        int r = 0;
        if(ind>1) 
        r = f(ind-2, dp);
        return dp[ind] = l+r;
    }
    public int climbStairs(int n) {
        int dp[] = new int[n+1];
        if(n<=2) return n;
        dp[1] = 1;
        dp[2] = 2;
        for(int i=3 ; i<=n ; i++)
        {
            dp[i] = dp[i-1]+dp[i-2];
        }
        // return dp[n];
        return f(n, dp);
    }
}