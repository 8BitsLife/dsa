/*
 * 1446. Consecutive Characters  [Easy]
 * https://leetcode.com/problems/consecutive-characters/
 * Tags: String
 * Runtime: 1 ms | Memory: 42.2 MB | Lang: java
 * Submitted: 2025-07-27  (id 1713415407)
 */
class Solution 
{
    public int maxPower(String s) 
    {
        int max=1;
        int count=1;
        for(int i=1;i<s.length();i++)
        {
            if(s.charAt(i)==s.charAt(i-1))
            count++;
            else
            count=1;
            max=Math.max(max,count);
        }
        return max;
    }
}
//using math.max at every instance
