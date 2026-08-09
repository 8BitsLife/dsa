/*
 * 344. Reverse String  [Easy]
 * https://leetcode.com/problems/reverse-string/
 * Tags: Two Pointers, String
 * Runtime: 4 ms | Memory: 48.9 MB | Lang: java
 * Submitted: 2025-07-18  (id 1702589055)
 */
class Solution
{
    public void reverseString(char[] s) 
    {
        int l=s.length-1;
        char ch;
        for(int i=0;l>=i;i++,l--)
        {
            ch=s[i];
            s[i]=s[l];
            s[l]=ch;
        }
        System.out.print(s);
    }
}
