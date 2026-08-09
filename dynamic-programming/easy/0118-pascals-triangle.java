/*
 * 118. Pascal's Triangle  [Easy]
 * https://leetcode.com/problems/pascals-triangle/
 * Tags: Array, Dynamic Programming
 * Runtime: 1 ms | Memory: 41.7 MB | Lang: java
 * Submitted: 2025-09-11  (id 1767352898)
 */
class Solution 
{
    public List<List<Integer>> generate(int numRows) 
    {
        List<List<Integer>> Pa = new ArrayList<>();
        List<Integer> row = new ArrayList<>();
        int val=1;
        Pa.add(new ArrayList<Integer>());
        Pa.get(0).add(val);
        for(int i=1;i<numRows;i++)
        {
            val=1;
            Pa.add(new ArrayList<Integer>());
            for(int j=0;j<i+1;j++)
            {
                Pa.get(i).add(val);
                val=(int)((long)val*(i-j)/(j+1));
            }
        }
        return Pa;
    }
}
