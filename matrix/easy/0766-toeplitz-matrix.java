/*
 * 766. Toeplitz Matrix  [Easy]
 * https://leetcode.com/problems/toeplitz-matrix/
 * Tags: Array, Matrix
 * Runtime: 0 ms | Memory: 44.4 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737167214)
 */
class Solution 
{
    public boolean isToeplitzMatrix(int[][] matrix) 
    {
        int r=matrix.length;
        int c=matrix[0].length;

        for(int i=0;i<r-1;i++)//avoiding out of bounds error
        {
            for(int j=0;j<c-1;j++)
            {
                if(matrix[i][j]!=matrix[i+1][j+1])
                return false;
            }
        }
        return true;
    }
}
