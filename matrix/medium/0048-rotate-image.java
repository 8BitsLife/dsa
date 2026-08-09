/*
 * 48. Rotate Image  [Medium]
 * https://leetcode.com/problems/rotate-image/
 * Tags: Array, Math, Matrix
 * Runtime: 0 ms | Memory: 42.5 MB | Lang: java
 * Submitted: 2025-08-16  (id 1736694624)
 */
class Solution 
{
    public void rotate(int[][] matrix) 
    {
        for(int i=0;i<matrix.length;i++)
        {
            for(int j=0;j<matrix[0].length;j++)
            {
                if(i>j)
                {
                    int p=matrix[i][j];
                    matrix[i][j]=matrix[j][i];
                    matrix[j][i]=p;
                }
            }
        }//taking transpose in place
        int l=matrix.length;
        int v=l-1;
        for(int i=0;i<matrix.length;i++)
        {
            for(int j=0;j<matrix[0].length;j++)
            {
                if(j<l/2)
                {
                    int p=matrix[i][j];
                    matrix[i][j]=matrix[i][v];
                    matrix[i][v]=p;
                    v--;
                }
            }
            v=l-1;
        }//taking mirror of the transpose that too in place
    }
}
