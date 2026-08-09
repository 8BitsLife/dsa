/*
 * 2710. Remove Trailing Zeros From a String  [Easy]
 * https://leetcode.com/problems/remove-trailing-zeros-from-a-string/
 * Tags: String
 * Runtime: 3 ms | Memory: 44.5 MB | Lang: java
 * Submitted: 2025-07-20  (id 1704796931)  [earlier version kept for comparison]
 */
class Solution 
{
    public String removeTrailingZeros(String num) 
    {
        int i=num.length()-1;
        while(true)
        {
            if(num.charAt(i)!='0')
            {
                break;
            }
            i--;
        }
        return num.substring(0,i+1);
    }
}
