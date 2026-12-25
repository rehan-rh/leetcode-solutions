class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> stack = new Stack<>();
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=nums2.length-1 ; i>=0 ; i--)
        {
            while(!stack.isEmpty() && stack.peek()<=nums2[i])
            {
                stack.pop();
            }
            map.put(nums2[i], stack.isEmpty()?-1:stack.peek());
            stack.push(nums2[i]);
        }
        int n = nums1.length;
        int res[] = new int[n];
        for(int i = 0 ; i<n ; i++)
        {
            res[i] = map.get(nums1[i]);
        }
        return res;
    }
}