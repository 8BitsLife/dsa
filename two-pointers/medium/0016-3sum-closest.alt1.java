/*
 * 16. 3Sum Closest  [Medium]
 * https://leetcode.com/problems/3sum-closest/
 * Tags: Array, Two Pointers, Sorting
 * Runtime: 18 ms | Memory: 45.5 MB | Lang: java
 * Submitted: 2026-07-08  (id 2061053160)  [earlier version kept for comparison]
 */
class Solution 
{
    public int threeSumClosest(int[] nums, int target) 
    {
        Arrays.sort(nums);
        int n=nums.length;
        int res=nums[0]+nums[1]+nums[2];

        for(int i=0; i<n; i++)
        {
            int left=i+1;
            int right=n-1;

            while(left<right)
            {
                int sum=nums[i]+nums[left]+nums[right];

                if(Math.abs(target-sum)<Math.abs(target-res))
                {
                    res=sum;
                }

                if(sum<target)
                {
                    left++;
                }
                else if(sum>target)
                {
                    right--;
                }
                else //sum==target
                {
                    return target;
                }
            }
        }
        return res;
    }
}
