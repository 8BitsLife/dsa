/*
 * 74. Search a 2D Matrix  [Medium]
 * https://leetcode.com/problems/search-a-2d-matrix/
 * Tags: Array, Binary Search, Matrix
 * Runtime: 0 ms | Memory: 42.1 MB | Lang: java
 * Submitted: 2025-08-15  (id 1736259839)
 */
class Solution 
{
    public boolean searchMatrix(int[][] matrix, int target) 
    {
        int rl=matrix.length;
        int cl=matrix[0].length;
        int mid,start=0,end=cl*rl-1;

        while(end>=start)
        {
            mid=(start+end)/2;
            if(matrix[mid/cl][mid%cl]==target)
            return true;
            else if(matrix[mid/cl][mid%cl]>target)
            end=mid-1;
            else
            start=mid+1;
        }
        return false;
    }
}
//binary search but converting 1D array index into 2D array index
