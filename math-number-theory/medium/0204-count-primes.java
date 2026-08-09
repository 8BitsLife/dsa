/*
 * 204. Count Primes  [Medium]
 * https://leetcode.com/problems/count-primes/
 * Tags: Array, Math, Enumeration, Number Theory, Primality Test, Sieve Theory, Prime Number Sieve
 * Runtime: 162 ms | Memory: 49.1 MB | Lang: java
 * Submitted: 2025-08-11  (id 1731338026)
 */
class Solution 
{
    public int countPrimes(int n) 
    {
        boolean primes[]=new boolean[n];
        for(int i=2;i<n;i++)
        primes[i]=true;

        for(int i=2;i<n;i++)
        {
            if(primes[i])
            {
                for(int k=2;i*k<n;k++)
                {
                    primes[i*k]=false;
                }
            }
        }
        int count=0;
        for(int i=0;i<n;i++)
        if(primes[i])
        count++;
        return count;
    }
}
