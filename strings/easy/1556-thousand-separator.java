/*
 * 1556. Thousand Separator  [Easy]
 * https://leetcode.com/problems/thousand-separator/
 * Tags: String
 * Runtime: 0 ms | Memory: 40.7 MB | Lang: java
 * Submitted: 2025-07-27  (id 1713635424)
 */
class Solution 
{
    public String thousandSeparator(int n) 
    {
        StringBuilder str=new StringBuilder();
        str.append(n);
        int l=str.length();
        for(int i=3;i<l;i+=3)
        {
            str.insert(l-i,".");
        }
        return str.toString();
    }
}
