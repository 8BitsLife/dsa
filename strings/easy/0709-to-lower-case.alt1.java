/*
 * 709. To Lower Case  [Easy]
 * https://leetcode.com/problems/to-lower-case/
 * Tags: String
 * Runtime: 6 ms | Memory: 42.6 MB | Lang: java
 * Submitted: 2025-07-18  (id 1702768917)  [earlier version kept for comparison]
 */
class Solution 
{
    public String toLowerCase(String s) 
    {
        String newstr="";
        for(int i=0;i<s.length();i++)
        {
            newstr=newstr+Character.toLowerCase(s.charAt(i));
        }
        return newstr;
    }
}
