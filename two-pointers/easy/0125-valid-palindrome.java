/*
 * 125. Valid Palindrome  [Easy]
 * https://leetcode.com/problems/valid-palindrome/
 * Tags: Two Pointers, String
 * Runtime: 129 ms | Memory: 46.1 MB | Lang: java
 * Submitted: 2025-07-06  (id 1688198687)
 */
import java.util.Scanner;
class Solution 
{
    public boolean isPalindrome(String str) 
    {
        str=str.toLowerCase();
        String newstr="";
        for(int i=0;i<str.length();i++)
        {
            if(Character.isLetterOrDigit(str.charAt(i)))
            newstr=newstr+str.charAt(i);
        }
        if(newstr=="")
        return true;
        int l=newstr.length();
        for(int i=0;l>=i;i++,l--)
        {
            if(newstr.charAt(i)!=newstr.charAt(l-1))
            return false;
        }
        return true;
    }
}
