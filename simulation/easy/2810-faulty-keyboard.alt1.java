/*
 * 2810. Faulty Keyboard  [Easy]
 * https://leetcode.com/problems/faulty-keyboard/
 * Tags: String, Simulation
 * Runtime: 22 ms | Memory: 46 MB | Lang: java
 * Submitted: 2025-07-20  (id 1704843583)  [earlier version kept for comparison]
 */
class Solution 
{
    public String finalString(String s) 
    {
        String newstr="";

        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='i')
            newstr=rev(newstr);
            else
            newstr=newstr+s.charAt(i);
        }
        return newstr;
    }

    String rev(String str)
    {
        String nstr="";
        for(int j=0;j<str.length();j++)
        {
            nstr=str.charAt(j)+nstr;
        }
        return nstr;
    }
}
