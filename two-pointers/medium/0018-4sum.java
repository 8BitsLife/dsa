/*
 * 18. 4Sum  [Medium]
 * https://leetcode.com/problems/4sum/
 * Tags: Array, Two Pointers, Sorting
 * Runtime: 20 ms | Memory: 45.7 MB | Lang: java
 * Submitted: 2026-07-09  (id 2062100167)
 */
class Solution 
{
    public List<List<Integer>> fourSum(int[] nums, int target) 
    {
        Arrays.sort(nums);
        int n=nums.length;
        List<List<Integer>> ans=new ArrayList<>();

        for(int i=0;i<n;i++)
        {
            if(i!=0 && nums[i]==nums[i-1])
                continue;
            for(int j=i+1;j<n;j++)
            {
                if(j!=i+1 && nums[j]==nums[j-1])
                    continue;
                int left=j+1;
                int right=n-1;

                while(left<right)
                {
                    long sum=0;
                    sum+=nums[i]; 
                    sum+=nums[j];
                    sum+=nums[left];
                    sum+=nums[right];
                    if(sum==target)
                    {
                        List<Integer> temp= new ArrayList<>(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        ans.add(temp);
                        left++;
                        right--;
                        while(left<right && nums[left]==nums[left-1])
                            left++;
                        while(left<right && nums[right]==nums[right+1])
                            right--;
                    }
                    else if(sum<target)
                    {
                        left++;
                    }
                    else
                    {
                        right--;
                    }
                }
            }
        }
        return ans;
    }
}

//most optimal approach possible
