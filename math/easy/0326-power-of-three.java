/*
 * 326. Power of Three  [Easy]
 * https://leetcode.com/problems/power-of-three/
 * Tags: Math, Recursion
 * Runtime: 8 ms | Memory: 44.1 MB | Lang: java
 * Submitted: 2025-08-11  (id 1731250959)
 */
class Solution 
{
    public boolean isPowerOfThree(int n) 
    {
        if(n<=0||n==2)
        return false;
        if(n==1)
        return true; //for 3 to the power 0
        while(true)
        {
            if(n==1)
            return true;
            if(n==2)
            return false;
            if(n%3!=0)
            return false;
            n=n/3;
        }
    }
}
