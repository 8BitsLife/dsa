/*
 * 2124. Check if All A's Appears Before All B's  [Easy]
 * https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/
 * Tags: String
 * Runtime: 7 ms | Memory: 42.7 MB | Lang: java
 * Submitted: 2025-07-19  (id 1703458350)  [earlier version kept for comparison]
 */
class Solution 
{
    public boolean checkString(String s) 
    {
        String a1="";
        String b1="";
        String sorted="";
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='a')
            a1=a1+ch;
            else
            b1=b1+ch;
        }
        sorted=a1+b1;
        if(sorted.equals(s))
        return true;
        else
        return false;
    }
}
//kind of brute force
