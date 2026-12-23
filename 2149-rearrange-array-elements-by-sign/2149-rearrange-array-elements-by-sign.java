class Solution {
    public int[] rearrangeArray(int[] nums) {
        List<Integer> pl = new ArrayList<>();
        List<Integer> nl = new ArrayList<>();
        int n = nums.length;
        for(int e:nums)
        {
            if(e>0)
            {
                pl.add(e);
            }
            else
            {
                nl.add(e);
            }
        }
        int res[] = new int[n];
        for(int i=0 ; i<n/2 ; i++)
        {
            res[2*i] = pl.get(i);
            res[2*i+1] = nl.get(i);
        }
        return res;
    }
}