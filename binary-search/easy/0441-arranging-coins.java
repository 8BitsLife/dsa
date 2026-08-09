/*
 * 441. Arranging Coins  [Easy]
 * https://leetcode.com/problems/arranging-coins/
 * Tags: Math, Binary Search
 * Runtime: 5 ms | Memory: 40.9 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737545962)
 */
class Solution 
{
    public int arrangeCoins(int n) 
    {
        int c=1;
        while(n-c>=0)
        {
            n=n-c;
            c++;
        }
        return c-1;
    }
}
