/*
 * 12. Integer to Roman  [Medium]
 * https://leetcode.com/problems/integer-to-roman/
 * Tags: Hash Table, Math, String
 * Runtime: 3 ms | Memory: 46.4 MB | Lang: java
 * Submitted: 2026-07-17  (id 2071492999)
 */
class Solution 
{
    public String intToRoman(int num) 
    {
        String rome[]={"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        int con[]={1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};

        StringBuilder sb= new StringBuilder();

        for(int i=0; i<con.length; i++)
        {
            int rem=num/con[i];
            while(rem!=0)
            {
                sb.append(rome[i]);
                rem--;
            }
            num=num%con[i];
        }
        return sb.toString();
    }
}
//this is how normal people it
//next ill do it like how cracked ones do it
//TC- O(1) as we are looping through a fixed no of elements which are 13
