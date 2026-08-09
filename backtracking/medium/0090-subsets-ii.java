/*
 * 90. Subsets II  [Medium]
 * https://leetcode.com/problems/subsets-ii/
 * Tags: Array, Backtracking, Bit Manipulation
 * Runtime: 3 ms | Memory: 45 MB | Lang: java
 * Submitted: 2026-07-01  (id 2052705934)
 */
class Solution 
{
    public List<List<Integer>> subsetsWithDup(int[] nums) 
    {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        findSub(0, nums, new ArrayList<>(), res);
        return res;
    }
    void findSub(int idx, int[] nums, List<Integer> curr, List<List<Integer>> res)
    {
        res.add(new ArrayList<>(curr));

        for(int i=idx;i<nums.length;i++)
        {
            if(i>idx && nums[i]==nums[i-1])
            continue;

            curr.add(nums[i]);
            findSub(i+1, nums, curr, res);
            curr.remove(curr.size()-1);
        }
    }
}
