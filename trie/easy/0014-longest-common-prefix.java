/*
 * 14. Longest Common Prefix  [Easy]
 * https://leetcode.com/problems/longest-common-prefix/
 * Tags: Array, String, Trie
 * Runtime: 1 ms | Memory: 42 MB | Lang: java
 * Submitted: 2025-09-08  (id 1763378645)
 */
class Solution 
{
    public String longestCommonPrefix(String[] strs) 
    {
        StringBuilder sb=new StringBuilder();
        boolean check=true;

        int minl=strs[0].length();
        for(int i=0;i<strs.length;i++)
        {
            if(minl>strs[i].length())
            minl=strs[i].length();
        }
        int k=0;
        outer:
        for(int i=0;i<minl;i++)
        {
            char ch=strs[0].charAt(i);
            for(int j=0;j<strs.length;j++)
            {
                if(ch!=strs[j].charAt(i))
                break outer;
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}
