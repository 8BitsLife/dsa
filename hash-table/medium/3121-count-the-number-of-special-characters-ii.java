/*
 * 3121. Count the Number of Special Characters II  [Medium]
 * https://leetcode.com/problems/count-the-number-of-special-characters-ii/
 * Tags: Hash Table, String
 * Runtime: 161 ms | Memory: 49.3 MB | Lang: java
 * Submitted: 2025-07-22  (id 1707408029)
 */
class Solution 
{
    public int numberOfSpecialChars(String word) 
    {
        String left="";
        String right="";
        char ch;
        int count=0;
        for(int i=0;i<word.length();i++)
        {
            ch=word.charAt(i);

            if(Character.isUpperCase(ch))
            {
                left=word.substring(0,i);
                right=word.substring(i+1);
                if(left.contains((ch+"").toLowerCase())&&!(right.contains((ch+"").toLowerCase())))
                count++;
                word=word.replace((ch+"").toLowerCase(),"6");
                word=word.replace((ch+"").toUpperCase(),"6");
            }
        }
        return count;
    }
}
