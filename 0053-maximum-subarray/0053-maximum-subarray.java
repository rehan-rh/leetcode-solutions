class Solution {
    public int maxSubArray(int[] nums) {
        int ms = Integer.MIN_VALUE;
        int cs = -(int)1e9;
        for(int e:nums)
        {
            cs = Math.max(e, cs+e);
            ms = Math.max(cs, ms);
        }
        return ms;
    }
}