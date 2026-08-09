/*
 * 60. Permutation Sequence  [Hard]
 * https://leetcode.com/problems/permutation-sequence/
 * Tags: Math, Recursion
 * Runtime: 2 ms | Memory: 43.1 MB | Lang: java
 * Submitted: 2026-07-06  (id 2058381049)
 */
class Solution 
{
    public String getPermutation(int n, int k) 
    {
        List<Integer> nums=new ArrayList<>();
        int fact=1;
        for(int i=1;i<n;i++)
        {
            fact=fact*i;
            nums.add(i);
        }
        nums.add(n);

        k=k-1;
        StringBuilder ans=new StringBuilder();

        while(true)
        {
            ans.append(nums.get(k/fact));
            nums.remove(k/fact);
            if(nums.isEmpty())
                break;
            k=k%fact;
            fact=fact/nums.size();
        }
        return ans.toString();
    }
}

//changed to stringbuilder
