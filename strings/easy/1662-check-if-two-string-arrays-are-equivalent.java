/*
 * 1662. Check If Two String Arrays are Equivalent  [Easy]
 * https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/
 * Tags: Array, String
 * Runtime: 0 ms | Memory: 41.5 MB | Lang: java
 * Submitted: 2025-07-22  (id 1707481039)
 */
class Solution 
{
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) 
    {
        StringBuilder str1=new StringBuilder();
        StringBuilder str2=new StringBuilder();

        for(String str:word1)
        str1.append(str);

        for(String str:word2)
        str2.append(str);

        if(str1.toString().equals(str2.toString()))
        return true;
        else
        return false;
    }
}
