/*
 * 885. Spiral Matrix III  [Medium]
 * https://leetcode.com/problems/spiral-matrix-iii/
 * Tags: Array, Matrix, Simulation
 * Runtime: 4 ms | Memory: 46.9 MB | Lang: java
 * Submitted: 2026-03-08  (id 1942008512)
 */
class Solution 
{
    public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) 
    {
        int[][] ans=new int[rows*cols][2];
        int r=rStart;
        int c=cStart;//taking in the initial pos
        int index=0;
        int steps=1;
        ans[index++]=new int[]{r,c}; //first coordinate of array of coordinates

        while(index<rows*cols)
        {
            for(int i=0;i<steps;i++)
            {
                c++;
                if(r>=0&&c>=0&&r<rows&&c<cols)
                    ans[index++]=new int[]{r,c};
                if(index==rows*cols)
                    return ans;
            }

            for(int i=0;i<steps;i++)
            {
                r++;
                if(r>=0&&c>=0&&r<rows&&c<cols)
                    ans[index++]=new int[]{r,c};
                if(index==rows*cols)
                    return ans;
            }
            steps++;
            for(int i=0;i<steps;i++)
            {
                c--;
                if(r>=0&&c>=0&&r<rows&&c<cols)
                    ans[index++]=new int[]{r,c};
                if(index==rows*cols)
                    return ans;
            }

            for(int i=0;i<steps;i++)
            {
                r--;
                if(r>=0&&c>=0&&r<rows&&c<cols)
                    ans[index++]=new int[]{r,c};
                if(index==rows*cols)
                    return ans;
            }
            steps++;
        }
        
        return ans;
    }
}
