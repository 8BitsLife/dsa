/*
 * 3210. Find the Encrypted String  [Easy]
 * https://leetcode.com/problems/find-the-encrypted-string/
 * Tags: String
 * Runtime: 7 ms | Memory: 43.8 MB | Lang: java
 * Submitted: 2025-07-21  (id 1706264121)  [earlier version kept for comparison]
 */
class Solution 
{
    public String getEncryptedString(String s, int k) 
    {
        int space;
        String newstr="";
        for(int i=0;i<s.length();i++)
        {
            space=(k+i)%s.length();
            newstr=newstr+s.charAt(space);
        }
        return newstr;
    }
}
