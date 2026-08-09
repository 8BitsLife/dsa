/*
 * 2319. Check if Matrix Is X-Matrix  [Easy]
 * https://leetcode.com/problems/check-if-matrix-is-x-matrix/
 * Tags: Array, Matrix
 * Runtime: 2 ms | Memory: 45.2 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737135157)
 */
class Solution 
{
    public boolean checkXMatrix(int[][] grid) 
    {
        int n=grid.length;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(i==j||i+j==n-1)
                {
                    if(grid[i][j]==0)
                    return false;
                }
                else
                {
                    if(grid[i][j]!=0)
                    return false;
                }
            }
        }
        return true;
    }
}
