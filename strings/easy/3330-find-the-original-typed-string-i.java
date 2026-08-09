/*
 * 3330. Find the Original Typed String I  [Easy]
 * https://leetcode.com/problems/find-the-original-typed-string-i/
 * Tags: String
 * Runtime: 1 ms | Memory: 42 MB | Lang: java
 * Submitted: 2025-08-17  (id 1738680353)
 */
class Solution 
{
    public int possibleStringCount(String word) 
    {
        int count=1;
        for(int i=0;i<word.length()-1;i++)
        {
            if(word.charAt(i)==word.charAt(i+1))//counting no of repeated chars
            count++;
        }
        return count;
    }
}
