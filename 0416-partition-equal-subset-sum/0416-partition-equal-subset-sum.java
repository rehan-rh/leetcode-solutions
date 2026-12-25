class Solution {
    int f(int a[], int target)
    {
        int n = a.length;
        int dp[][] = new int[n][target+1];
        for(int i=0 ; i<n ; i++) dp[i][0] = 1;
        if(a[0]<=target)
        dp[0][a[0]] = 1;
        for(int ind=1 ; ind<n ; ind++)
        {
            for(int t=1 ; t<=target ; t++)
            {
                int p = 0;
                if(a[ind]<=t)
                p = dp[ind-1][t-a[ind]];
                int np = dp[ind-1][t];

                dp[ind][t] = Math.max(p, np);
            }
        }
        return dp[n-1][target];
    }
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int e:nums) sum+=e;
        if(sum%2!=0) return false;
        return f(nums, sum/2)==1;
    }
}