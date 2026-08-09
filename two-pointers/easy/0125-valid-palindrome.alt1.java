/*
 * 125. Valid Palindrome  [Easy]
 * https://leetcode.com/problems/valid-palindrome/
 * Tags: Two Pointers, String
 * Runtime: 249 ms | Memory: 46.3 MB | Lang: java
 * Submitted: 2025-07-06  (id 1688175561)  [earlier version kept for comparison]
 */
import java.util.Scanner;
class Solution 
{
    public boolean isPalindrome(String s) 
    {
        String str=s;
        str=str.toLowerCase();
        String newstr="";
        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            if(Character.isLetter(ch)||Character.isDigit(ch))
            newstr=newstr+ch;
        }
        String newstrrev="";
        for(int i=0;i<newstr.length();i++)
        {
            char ch1=newstr.charAt(i);
            newstrrev=ch1+newstrrev;
        }
        if(newstr.equals(newstrrev))
        return true;
        else
        return false;
    }
}
