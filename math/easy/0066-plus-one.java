/*
 * 66. Plus One  [Easy]
 * https://leetcode.com/problems/plus-one/
 * Tags: Array, Math
 * Runtime: 0 ms | Memory: 41.9 MB | Lang: java
 * Submitted: 2025-07-22  (id 1707534449)
 */
class Solution 
{
    public int[] plusOne(int[] digits) 
    {
        int l=digits.length;
        while(true)
        {
            if(digits[l-1]<9)
            {
                digits[l-1]+=1;
                break;
            }
            else
            {
                digits[l-1]=0;
                l--;
                if(l==0)
                break;
            }
        }

        if(digits[0]==0)
        {
            int newdigits[]=new int[digits.length+1];
            newdigits[0]=1;
            for(int i=0;i<digits.length;i++)
            {
                newdigits[i+1]=digits[i];
            }
            return newdigits;
        }

        return digits;

    }
}
