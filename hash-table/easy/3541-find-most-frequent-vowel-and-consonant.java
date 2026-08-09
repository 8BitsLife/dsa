/*
 * 3541. Find Most Frequent Vowel and Consonant  [Easy]
 * https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/
 * Tags: Hash Table, String, Counting
 * Runtime: 1 ms | Memory: 42.4 MB | Lang: java
 * Submitted: 2025-07-20  (id 1704961176)
 */
class Solution 
{
    public int maxFreqSum(String s) 
    {
        int count[]=new int[26];

        for(int i=0;i<s.length();i++)
        {
            count[s.charAt(i)-'a']+=1;
        }

        int max_c=0;
        int max_v=0;

        for(int i=0;i<count.length;i++)
        {
            if(i==0||i==4||i==8||i==14||i==20)
            {
                if(max_v<count[i])
                max_v=count[i];
            }
            else
            {
                if(max_c<count[i])
                max_c=count[i];
            }
        }

        return (max_c+max_v);
    }
}
