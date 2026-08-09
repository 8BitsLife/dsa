/*
 * 1422. Maximum Score After Splitting a String  [Easy]
 * https://leetcode.com/problems/maximum-score-after-splitting-a-string/
 * Tags: String, Prefix Sum
 * Runtime: 14 ms | Memory: 44.9 MB | Lang: java
 * Submitted: 2025-07-27  (id 1713347334)  [earlier version kept for comparison]
 */
class Solution 
{
    public int maxScore(String s) 
    {
        int c0=0;
        int c1=0;
        String str="";
        int max=0;
        for(int i=0;i<s.length();i++)
        {
            str=s.substring(0,i+1);
            if(str.isEmpty())
            break;
            for(int j=0;j<str.length();j++)
            {
                if(str.charAt(j)=='0')
                c0++;
            }
            str=s.substring(i+1);
            if(str.isEmpty())
            break;
            for(int j=0;j<str.length();j++)
            {
                if(str.charAt(j)=='1')
                c1++;
            }
            if((c0+c1)>max)
            max=c0+c1;
            c0=0;
            c1=0;
        }
        return max;
    }
}
