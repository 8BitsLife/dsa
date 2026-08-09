/*
 * 867. Transpose Matrix  [Easy]
 * https://leetcode.com/problems/transpose-matrix/
 * Tags: Array, Matrix, Simulation
 * Runtime: 0 ms | Memory: 45 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737101619)
 */
class Solution 
{
    public int[][] transpose(int[][] matrix) 
    {
        int r=matrix.length;
        int c=matrix[0].length;
        int ans[][]=new int[c][r];
        for(int i=0;i<c;i++)
        {
            for(int j=0;j<r;j++)
            {
                ans[i][j]=matrix[j][i];
            }
        }
        return ans;
    }
}
