/*
 * 771. Jewels and Stones  [Easy]
 * https://leetcode.com/problems/jewels-and-stones/
 * Tags: Hash Table, String
 * Runtime: 1 ms | Memory: 42.1 MB | Lang: java
 * Submitted: 2025-08-03  (id 1722093471)
 */
class Solution 
{
    public int numJewelsInStones(String jewels, String stones) 
    {
        String ch="";
        int count=0;
        for(int i=0;i<stones.length();i++)
        {
            ch=stones.substring(i,i+1);
            if(jewels.contains(ch))
            count++;
        }
        return count;
    }
}
