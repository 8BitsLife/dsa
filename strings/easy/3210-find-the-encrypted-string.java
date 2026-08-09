/*
 * 3210. Find the Encrypted String  [Easy]
 * https://leetcode.com/problems/find-the-encrypted-string/
 * Tags: String
 * Runtime: 1 ms | Memory: 42.1 MB | Lang: java
 * Submitted: 2025-07-21  (id 1706266344)
 */
class Solution 
{
    public String getEncryptedString(String s, int k) 
    {
        int space;
        StringBuilder str=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            space=(k+i)%s.length();
            str.append(s.charAt(space));
        }
        return str.toString();
    }
}
