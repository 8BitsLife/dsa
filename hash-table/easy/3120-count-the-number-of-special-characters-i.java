/*
 * 3120. Count the Number of Special Characters I  [Easy]
 * https://leetcode.com/problems/count-the-number-of-special-characters-i/
 * Tags: Hash Table, String
 * Runtime: 3 ms | Memory: 43 MB | Lang: java
 * Submitted: 2025-07-22  (id 1707313403)
 */
class Solution 
{
    public int numberOfSpecialChars(String word) 
    {
        int count=0;
        String ch="";
        for(int i=0;i<word.length();i++)
        {
            ch=word.substring(i,i+1);
            if(Character.isLowerCase(ch.charAt(0)))
            if(word.contains(ch)&&word.contains(ch.toUpperCase()))
            {
                word=word.replace(ch,"9");
                count++;
            }
        }
        return count;
    }
}
