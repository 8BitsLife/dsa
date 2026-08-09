/*
 * 557. Reverse Words in a String III  [Easy]
 * https://leetcode.com/problems/reverse-words-in-a-string-iii/
 * Tags: Two Pointers, String
 * Runtime: 307 ms | Memory: 46.7 MB | Lang: java
 * Submitted: 2025-07-18  (id 1702737935)
 */
class Solution 
{
    public String reverseWords(String s) 
    {
        String whole_rev="";
        for(int i=0;i<s.length();i++)
        {
            whole_rev=s.charAt(i)+whole_rev;
        }
        String word_rev="";
        int l=0;
        whole_rev=whole_rev+" ";
        
        for(int i=0;i<whole_rev.length();i++)
        {
            if(whole_rev.charAt(i)==' ')
            {
                word_rev=whole_rev.substring(l,i)+" "+word_rev;
                l=i+1;
            }
        }
        word_rev=word_rev.substring(0,word_rev.length()-1);
        return word_rev;
    }
}
