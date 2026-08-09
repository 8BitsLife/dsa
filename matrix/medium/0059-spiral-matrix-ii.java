/*
 * 59. Spiral Matrix II  [Medium]
 * https://leetcode.com/problems/spiral-matrix-ii/
 * Tags: Array, Matrix, Simulation
 * Runtime: 0 ms | Memory: 42.9 MB | Lang: java
 * Submitted: 2026-03-07  (id 1940962083)
 */
class Solution 
{
    public int[][] generateMatrix(int n) 
    {
        int matrix[][]=new int[n][n];
        int start=1;

        int srow=0;int scol=0;int erow=matrix.length-1;int ecol=matrix[0].length-1;
        while(srow<=erow&&scol<=ecol)
        {
            //for the top wall of the matrix
            for(int j=scol;j<=ecol;j++)
            {
                matrix[srow][j]=start++;
            }

            for(int i=srow+1;i<=erow;i++)
            {
                matrix[i][ecol]=start++;
            }

            for(int j=ecol-1;j>=scol;j--)
            {
                if(srow==erow)
                    break;
                matrix[erow][j]=start++;
            }

            for(int i=erow-1;i>srow;i--)
            {
                if(scol==ecol)
                    break;
                matrix[i][scol]=start++;
            }

            srow++;
            scol++;
            erow--;
            ecol--;
        }

        return matrix;
    }
}

//nothing diff than spiral matrix 1, its just that we have to enter the elements in the matrix rather than printing the matrix itself
