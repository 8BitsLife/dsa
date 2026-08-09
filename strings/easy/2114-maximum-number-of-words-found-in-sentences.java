/*
 * 2114. Maximum Number of Words Found in Sentences  [Easy]
 * https://leetcode.com/problems/maximum-number-of-words-found-in-sentences/
 * Tags: Array, String
 * Runtime: 3 ms | Memory: 44.8 MB | Lang: java
 * Submitted: 2025-08-01  (id 1719773190)
 */
class Solution 
{
    public int mostWordsFound(String[] sentences) 
    {
        int max=0;
        for(int i=0;i<sentences.length;i++)
        {
            max=Math.max(max, sentences[i].split(" ").length);
        }
        return max;
    }
}
