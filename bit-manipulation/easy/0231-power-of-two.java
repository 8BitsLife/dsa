/*
 * 231. Power of Two  [Easy]
 * https://leetcode.com/problems/power-of-two/
 * Tags: Math, Bit Manipulation, Recursion
 * Runtime: 0 ms | Memory: 41.5 MB | Lang: java
 * Submitted: 2025-08-11  (id 1731227471)
 */
class Solution 
{
    public boolean isPowerOfTwo(int n) 
    {
        if(n==0)
        return false;
        while(true)
        {
            if(n==1)
            break;
            if(n%2!=0)
            return false;
            n=n/2;
        }
        return true;
    }
}
