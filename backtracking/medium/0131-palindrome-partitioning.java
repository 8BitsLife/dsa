/*
 * 131. Palindrome Partitioning  [Medium]
 * https://leetcode.com/problems/palindrome-partitioning/
 * Tags: String, Dynamic Programming, Backtracking
 * Runtime: 8 ms | Memory: 65.4 MB | Lang: java
 * Submitted: 2026-07-06  (id 2058409611)
 */
class Solution 
{
    public List<List<String>> partition(String s) 
    {
        List<List<String>> res=new ArrayList<>();
        List<String> path=new ArrayList<>();
        part(0, s, res, path);
        return res;
    }

    void part(int idx, String s, List<List<String>> res, List<String> path)
    {
        if(idx==s.length())
        {
            res.add(new ArrayList<>(path));
            return;
        }
        for(int i=idx; i<s.length(); i++)
        {
            if(isPalin(idx, i, s))
            {
                path.add(s.substring(idx, i+1));
                part(i+1, s, res, path);
                path.remove(path.size()-1);
            }
        }
    }
    boolean isPalin(int start, int end, String s)
    {
        while(start<end)
        {
            if(s.charAt(start) != s.charAt(end))
                return false;
            start++;
            end--;
        }
        return true;
    }
}

//how the hell are you doing this in 4ms bro, like the the best i could do is 7ms
