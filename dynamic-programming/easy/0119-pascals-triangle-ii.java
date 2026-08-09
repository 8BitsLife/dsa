/*
 * 119. Pascal's Triangle II  [Easy]
 * https://leetcode.com/problems/pascals-triangle-ii/
 * Tags: Array, Dynamic Programming
 * Runtime: 0 ms | Memory: 41.3 MB | Lang: java
 * Submitted: 2025-09-11  (id 1767323166)
 */
class Solution 
{
    public List<Integer> getRow(int rowIndex) 
    {
        List<Integer> Pa = new ArrayList<>();

        int val=1;
        Pa.add(val);

        for(int j=0;j<rowIndex;j++)
        {
            val=(int)((long)val*(rowIndex-j)/(j+1));
            Pa.add(val);
        }
        return Pa;
    }
}
