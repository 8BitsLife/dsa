/*
 * 383. Ransom Note  [Easy]
 * https://leetcode.com/problems/ransom-note/
 * Tags: Hash Table, String, Counting
 * Runtime: 18 ms | Memory: 45.3 MB | Lang: java
 * Submitted: 2025-07-25  (id 1711165959)
 */
class Solution 
{
    public boolean canConstruct(String ransomNote, String magazine) 
    {
        String ch="";
        for(int i=0;i<magazine.length();i++)
        {
            ch=magazine.substring(i,i+1);
            if(ransomNote.contains(ch))
            {
                ransomNote=ransomNote.replaceFirst(ch,"");
            }
            if(ransomNote.isEmpty())
            return true;
        }
        return false;
    }
}
