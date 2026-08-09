/*
 * 13. Roman to Integer  [Easy]
 * https://leetcode.com/problems/roman-to-integer/
 * Tags: Hash Table, Math, String
 * Runtime: 5 ms | Memory: 47.2 MB | Lang: java
 * Submitted: 2026-07-17  (id 2071360279)  [earlier version kept for comparison]
 */
class Solution 
{
    public int romanToInt(String s) 
    {
        HashMap<Character, Integer> ro=new HashMap<>();
        ro.put('I',1);
        ro.put('V',5);
        ro.put('X',10);
        ro.put('L',50);
        ro.put('C',100);
        ro.put('D',500);
        ro.put('M',1000);
        int sum=0;
        for(int i=0; i<s.length()-1; i++)
        {
            if(ro.get(s.charAt(i))<ro.get(s.charAt(i+1)))
                sum-=ro.get(s.charAt(i));
            else
                sum+=ro.get(s.charAt(i));
        }
        sum+=ro.get(s.charAt(s.length()-1));
        return sum;
    }
}
//hashmap was the key indeed
