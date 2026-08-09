/*
 * 31. Next Permutation  [Medium]
 * https://leetcode.com/problems/next-permutation/
 * Tags: Array, Two Pointers
 * Runtime: 0 ms | Memory: 44.5 MB | Lang: java
 * Submitted: 2026-07-04  (id 2055798199)
 */
class Solution 
{
    public void nextPermutation(int[] nums) 
    {
        int n=nums.length;
        int idx=-1;

        for(int i=n-2; i>=0; i--)
        {
            if(nums[i]<nums[i+1])
            {
                idx=i;
                break;
            }
        } //here i am finding a break point or element that breaks the increasing order

        if(idx==-1)
        {
            rev(nums, 0, n-1);
            return;
        } //if the element is not found so we return the reversed array

        for(int i=n-1; i>idx; i--)
        {
            if(nums[i]>nums[idx])
            {
                int temp=nums[i];
                nums[i]=nums[idx];
                nums[idx]=temp;
                break;
            }
        } //find nge and swap with it
        rev(nums, idx+1, n-1); //reverse the suffix (elements after idx)
        return;
    }

    public void rev(int[] nums, int left, int right)
    {
        while(left<right)
        {
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
        return;
    } 
}

//lets see if the streak continues lol_xd
