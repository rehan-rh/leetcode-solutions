class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int c = 0;
        int mc = 0;
        for(int e:nums)
        {
            if(e==1)
            {
                c++;
            }
            else
            {
                mc = Math.max(c, mc);
                c = 0;
            }
        }
        mc = Math.max(c, mc);
        return mc;
    }
}