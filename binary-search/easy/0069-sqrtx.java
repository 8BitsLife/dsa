/*
 * 69. Sqrt(x)  [Easy]
 * https://leetcode.com/problems/sqrtx/
 * Tags: Math, Binary Search, Newton's Method
 * Runtime: 1 ms | Memory: 42.7 MB | Lang: java
 * Submitted: 2026-08-06  (id 2097219423)
 */
class Solution 
{
    public int mySqrt(int x) 
    {
        int l=1,r=x;
        while(l<=r)
        {
            int mid=l+(r-l)/2;

            if((long)mid*mid<x)
                l=mid+1;
            else if((long)mid*mid==x)
                return mid;
            else
                r=mid-1;
        }
        return Math.round(r);
    }
}
//quick binary sort, if no direct root then return l or r
//forgot overflow lol
