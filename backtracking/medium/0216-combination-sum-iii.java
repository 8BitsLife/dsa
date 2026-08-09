/*
 * 216. Combination Sum III  [Medium]
 * https://leetcode.com/problems/combination-sum-iii/
 * Tags: Array, Backtracking
 * Runtime: 0 ms | Memory: 42.6 MB | Lang: java
 * Submitted: 2026-07-02  (id 2053226987)
 */
class Solution 
{
    public List<List<Integer>> combinationSum3(int k, int n) 
    {
        List<List<Integer>> res = new ArrayList<>();
        comb3(1, k, n, new ArrayList<>(), res);
        return res;
    }

    void comb3(int idx, int k, int sum, List<Integer> curr, List<List<Integer>> res)
    {
        if(k==0 && sum==0)
        {
            res.add(new ArrayList<>(curr));
            return;
        }
        if(k==0)
            return;
        if(sum<0)
            return;

        for(int i=idx;i<=9;i++)
        {
            if(i>sum)
                break;
            curr.add(i);
            comb3(i+1, k-1, sum-i, curr, res);
            curr.remove(curr.size()-1);
        }
    }
}

//lol its just pick and not pick but through indexes here
