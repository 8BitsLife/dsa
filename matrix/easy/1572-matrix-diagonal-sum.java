/*
 * 1572. Matrix Diagonal Sum  [Easy]
 * https://leetcode.com/problems/matrix-diagonal-sum/
 * Tags: Array, Matrix
 * Runtime: 1 ms | Memory: 44.8 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737116892)
 */
class Solution 
{
    public int diagonalSum(int[][] mat) 
    {
        int l=mat.length;
        int sum=0;
        for(int i=0;i<l;i++)
        {
            for(int j=0;j<l;j++)
            {
                if(i==j||i+j==l-1)
                sum=sum+mat[i][j];
            }
        }
        return sum;
    }
}
