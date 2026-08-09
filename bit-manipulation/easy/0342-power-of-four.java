/*
 * 342. Power of Four  [Easy]
 * https://leetcode.com/problems/power-of-four/
 * Tags: Math, Bit Manipulation, Recursion
 * Runtime: 0 ms | Memory: 40.9 MB | Lang: java
 * Submitted: 2025-08-11  (id 1731260709)
 */
class Solution 
{
    public boolean isPowerOfFour(int n) 
    {
        if(n<=0)
        return false;
        if(n==1)
        return true;
        while(true)
        {
            if(n==1)
            return true;
            else if(n==2||n==3)
            return false;
            if(n%4!=0)
            return false;
            n=n/4;
        }
    }
}
