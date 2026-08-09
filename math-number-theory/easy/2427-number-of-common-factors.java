/*
 * 2427. Number of Common Factors  [Easy]
 * https://leetcode.com/problems/number-of-common-factors/
 * Tags: Math, Enumeration, Number Theory, Euclidean Algorithm, Greatest Common Divisor
 * Runtime: 0 ms | Memory: 40.5 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737772279)
 */
class Solution 
{
    public int commonFactors(int a, int b) 
    {
        int count=0;
        if(a>b)
        {
            for(int i=1;i<=b;i++)
            {
                if(a%i==0&&b%i==0)
                count++;
            }
        }
        else
        {
            for(int i=1;i<=a;i++)
            {
                if(a%i==0&&b%i==0)
                count++;
            }
        }
        return count;
    }
}
