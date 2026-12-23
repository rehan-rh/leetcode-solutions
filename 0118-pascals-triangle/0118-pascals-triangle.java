class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ml = new ArrayList<>();
        int n = numRows;
        for(int i=0 ; i<n ; i++)
        {
            List<Integer> al = new ArrayList<>();
            for(int j=0 ; j<=i ; j++)
            {
                if(j==0 || j==i)
                {
                    al.add(1);
                }
                else
                {
                    al.add(ml.get(i-1).get(j)+ml.get(i-1).get(j-1));
                }
            }
            ml.add(al);
        }
        return ml;
    }
}