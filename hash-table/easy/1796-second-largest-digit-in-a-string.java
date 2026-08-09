/*
 * 1796. Second Largest Digit in a String  [Easy]
 * https://leetcode.com/problems/second-largest-digit-in-a-string/
 * Tags: Hash Table, String
 * Runtime: 2 ms | Memory: 42.5 MB | Lang: java
 * Submitted: 2025-08-01  (id 1719600837)
 */
class Solution 
{
    public int secondHighest(String s) 
    {
        int j=0;
        for(int i=9;i>=0;i--)
        {
            if(s.contains(String.valueOf(i)))
            {
                s=s.replace(String.valueOf(i),"");
                j=i;
                break;
            }
        }

        for(int i=j;i>=0;i--)
        {
            if(s.contains(String.valueOf(i)))
            {
                s=s.replace(String.valueOf(i),"");
                return i;
            }
        }
        return -1;
    }
}
