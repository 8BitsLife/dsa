/*
 * 58. Length of Last Word  [Easy]
 * https://leetcode.com/problems/length-of-last-word/
 * Tags: String
 * Runtime: 1 ms | Memory: 41.5 MB | Lang: java
 * Submitted: 2025-07-19  (id 1703133540)
 */
class Solution 
{
    public int lengthOfLastWord(String s) 
    {
        String a[]=s.split(" ");
        return (a[a.length-1]).length();
    }
}
//you can also trim it and start a loop from the end and stop for ' '
