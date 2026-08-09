/*
 * 78. Subsets  [Medium]
 * https://leetcode.com/problems/subsets/
 * Tags: Array, Backtracking, Bit Manipulation
 * Runtime: 3 ms | Memory: 44.4 MB | Lang: java
 * Submitted: 2026-07-01  (id 2052625303)  [earlier version kept for comparison]
 */
class Solution 
{
    public List<List<Integer>> subsets(int[] nums) 
    {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        generateSub(nums, 0, new ArrayList<>(), res);
        return res;
    }

    void generateSub(int[] nums, int i, List<Integer> curr, List<List<Integer>> res)
    {
        if(i==nums.length)
        {
            res.add(new ArrayList<>(curr));
            return;
        }

        curr.add(nums[i]);
        generateSub(nums, i+1, curr, res);
        curr.remove(curr.size()-1);
        generateSub(nums, i+1, curr, res);
    }
}

//used PICK / NOT PICK again lol
