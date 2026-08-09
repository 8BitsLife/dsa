/*
 * 509. Fibonacci Number  [Easy]
 * https://leetcode.com/problems/fibonacci-number/
 * Tags: Math, Dynamic Programming, Recursion, Memoization
 * Runtime: 6 ms | Memory: 40.5 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737285182)
 */
class Solution 
{
    public int fib(int n) //simple recursion
    {
        if(n==0)
        return 0;
        else if(n<=2)
        return 1;
        else
        return fib(n-1)+fib(n-2);
    }
}
