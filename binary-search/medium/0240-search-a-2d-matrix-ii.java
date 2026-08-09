/*
 * 240. Search a 2D Matrix II  [Medium]
 * https://leetcode.com/problems/search-a-2d-matrix-ii/
 * Tags: Array, Binary Search, Divide and Conquer, Matrix
 * Runtime: 5 ms | Memory: 45.9 MB | Lang: java
 * Submitted: 2025-08-15  (id 1736303048)
 */
class Solution 
{
    public boolean searchMatrix(int[][] matrix, int target) 
    {
        int r=matrix.length;
        int c=matrix[0].length;
        int i=0,j=c-1;
        while(i<r&&j>=0)
        {
            if(matrix[i][j]==target)
            return true;
            else if(matrix[i][j]>target)
            j--;
            else
            i++;
        }
        return false;
    }
}
//by staircase ot top-right method
