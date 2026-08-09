/*
 * 3033. Modify the Matrix  [Easy]
 * https://leetcode.com/problems/modify-the-matrix/
 * Tags: Array, Matrix
 * Runtime: 1 ms | Memory: 45.9 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737862495)
 */
class Solution 
{
    public int[][] modifiedMatrix(int[][] matrix) 
    {
        for(int i=0;i<matrix.length;i++)
        {
            for(int j=0;j<matrix[0].length;j++)
            {
                if(matrix[i][j]==-1)
                {
                    matrix[i][j]=largest(matrix,j);
                }
            }
        }
        return matrix;
    }
    int largest(int[][] matrix,int c)
    {
        int max=0;
        for(int k=0;k<matrix.length;k++)
        {
            if(max<=matrix[k][c])
            max=matrix[k][c];
        }
        return max;
    }
}
