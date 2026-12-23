class Solution {
    void reverse(int l, int h, int a[])
    {
        while(l<h)
        {
            int temp = a[l];
            a[l] = a[h];
            a[h] = temp;
            l++;
            h--;
        }
    }
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for(int i=0 ; i<n ; i++)
        {
            for(int j=0 ; j<i ; j++)
            {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for(int a[] : matrix)
        {
            reverse(0, n-1, a);
        }
    }
}