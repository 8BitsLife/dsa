/*
 * 258. Add Digits  [Easy]
 * https://leetcode.com/problems/add-digits/
 * Tags: Math, Simulation, Number Theory
 * Runtime: 1 ms | Memory: 40.9 MB | Lang: java
 * Submitted: 2025-08-10  (id 1730540407)
 */
class Solution 
{
    public int addDigits(int num) 
    {
        int sum=0;
        int n=num;
        while(n>9)
        {
            for(int i=n;i>0;i=i/10)
            {
                sum=sum+(i%10);
            }
            n=sum;
            sum=0;
        }
        return n;
    }
}
