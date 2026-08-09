/*
 * 9. Palindrome Number  [Easy]
 * https://leetcode.com/problems/palindrome-number/
 * Tags: Math
 * Runtime: 7 ms | Memory: 44.7 MB | Lang: java
 * Submitted: 2025-07-07  (id 1690087153)
 */
class Solution 
{
    public boolean isPalindrome(int x) 
    {
        String s =x+"";
        int l=s.length();
        for(int i=0;l>=i;i++,l--)
        {
            if(s.charAt(i)!=s.charAt(l-1))
            {
                return false;
            }
        }
        return true;
    }
}
