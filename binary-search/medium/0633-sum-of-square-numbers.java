/*
 * 633. Sum of Square Numbers  [Medium]
 * https://leetcode.com/problems/sum-of-square-numbers/
 * Tags: Math, Two Pointers, Binary Search
 * Runtime: 4 ms | Memory: 42.3 MB | Lang: java
 * Submitted: 2026-07-16  (id 2070444280)
 */
class Solution 
{
    public boolean judgeSquareSum(int c) 
    {
        long right=(int)Math.sqrt(c);
        long left=0;

        while(left<=right)
        {
            long sum=left*left+right*right;
            if(sum==c)
                return true;
            else if(sum<c)
                left++;
            else
                right--;
        }
        return false;
    }
}
//lol two pointer helped me
