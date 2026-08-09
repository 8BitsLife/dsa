/*
 * 409. Longest Palindrome  [Easy]
 * https://leetcode.com/problems/longest-palindrome/
 * Tags: Hash Table, String, Greedy
 * Runtime: 7 ms | Memory: 43.4 MB | Lang: java
 * Submitted: 2026-07-14  (id 2066769878)
 */
class Solution 
{
    public int longestPalindrome(String s) 
    {
        HashMap<Character, Integer> map= new HashMap<>();
        for(int i=0; i<s.length(); i++)
        {
            char ch=s.charAt(i);
            map.merge(ch, 1, Integer::sum);
        }
        int sum=0;
        boolean check=false;
        for(Map.Entry<Character, Integer> entry: map.entrySet())
        {
            if(entry.getValue()%2==0)
            {
                sum=sum+entry.getValue();
            }
            else
            {
                check=true;
                sum=sum+entry.getValue()-1;
            }
        }
        if(check)
            sum++;
        return sum;
    }
}
