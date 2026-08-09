/*
 * 2269. Find the K-Beauty of a Number  [Easy]
 * https://leetcode.com/problems/find-the-k-beauty-of-a-number/
 * Tags: Math, String, Sliding Window
 * Runtime: 1 ms | Memory: 40.6 MB | Lang: java
 * Submitted: 2025-07-19  (id 1703863070)  [earlier version kept for comparison]
 */
class Solution 
{
    public int divisorSubstrings(int num, int k) 
    {
        String breaker="";
        String n=num+"";
        int i=0;
        int count=0;
        while (true)
        {
            breaker=n.substring(i,i+k);
            if(ischeck(breaker,num))
            count++;
            if((i+k)==n.length())
            break;
            i++;
        }
        return count;
    }
    boolean ischeck(String str,int h)
    {
        int num_part=Integer.parseInt(str);
        if(num_part==0)
        return false;
        if(h%num_part==0)
        return true;
        else
        return false;
    }
}
