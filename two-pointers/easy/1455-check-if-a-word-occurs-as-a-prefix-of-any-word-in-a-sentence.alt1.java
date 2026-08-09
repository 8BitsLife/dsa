/*
 * 1455. Check If a Word Occurs As a Prefix of Any Word in a Sentence  [Easy]
 * https://leetcode.com/problems/check-if-a-word-occurs-as-a-prefix-of-any-word-in-a-sentence/
 * Tags: Two Pointers, String, String Matching
 * Runtime: 1 ms | Memory: 41.3 MB | Lang: java
 * Submitted: 2025-07-27  (id 1713512487)  [earlier version kept for comparison]
 */
class Solution 
{
    public int isPrefixOfWord(String sentence, String searchWord) 
    {
        
        String a[]=sentence.split("\\s+");
        for(int i=0;i<a.length;i++)
        {
            if(a[i].startsWith(searchWord))
            return i+1;
        }
        return -1;
    }
}
