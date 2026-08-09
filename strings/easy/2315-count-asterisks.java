/*
 * 2315. Count Asterisks  [Easy]
 * https://leetcode.com/problems/count-asterisks/
 * Tags: String
 * Runtime: 3 ms | Memory: 41.5 MB | Lang: java
 * Submitted: 2025-07-20  (id 1704758994)
 */
class Solution 
{
    public int countAsterisks(String s) 
    {
        char ch;
        int c1=0;
        int count=0;
        for(int i=0;i<s.length();i++)
        {
            ch=s.charAt(i);
            
            if(ch=='|')
            c1++;
            if(c1==0||c1==2)
            {
                if(ch=='*')
                count++;
                c1=0;
            }
        }
        return count;
    }
}
