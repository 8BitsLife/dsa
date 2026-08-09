/*
 * 2138. Divide a String Into Groups of Size k  [Easy]
 * https://leetcode.com/problems/divide-a-string-into-groups-of-size-k/
 * Tags: String, Simulation
 * Runtime: 5 ms | Memory: 42.9 MB | Lang: java
 * Submitted: 2025-07-19  (id 1703810042)
 */
public class Solution
{
    public String[] divideString(String s, int k, char fill) 
    {
        int d=(s.length())%k;
        if(d!=0)
        {
            for(int i=1;i<=(k-d);i++)
            {
                s=s+fill;
            }
        }
        String a[]=new String[s.length()/k];
        
        for(int i=0,b=0;i<(s.length()/k);i++)
        {
            a[i]=s.substring(b,b+k);
            b=b+k;
        }
        
        return a;
    }
}
