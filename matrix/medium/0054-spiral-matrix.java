/*
 * 54. Spiral Matrix  [Medium]
 * https://leetcode.com/problems/spiral-matrix/
 * Tags: Array, Matrix, Simulation
 * Runtime: 0 ms | Memory: 43 MB | Lang: java
 * Submitted: 2026-03-07  (id 1940954915)
 */
class Solution 
{
    public List<Integer> spiralOrder(int[][] matrix) 
    {
        int srow=0;int scol=0;int erow=matrix.length-1;int ecol=matrix[0].length-1;
        List<Integer> el = new ArrayList<>();

        while(srow<=erow&&scol<=ecol)
        {
            //for the top wall of the matrix
            for(int j=scol;j<=ecol;j++)
            {
                el.add(matrix[srow][j]);
            }

            for(int i=srow+1;i<=erow;i++)
            {
                el.add(matrix[i][ecol]);
            }

            for(int j=ecol-1;j>=scol;j--)
            {
                if(srow==erow)
                    break;
                el.add(matrix[erow][j]);
            }

            for(int i=erow-1;i>srow;i--)
            {
                if(scol==ecol)
                    break;
                el.add(matrix[i][scol]);
            }

            srow++;
            scol++;
            erow--;
            ecol--;
        }

        return el;
    }
}
