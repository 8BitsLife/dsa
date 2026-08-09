/*
 * 13. Roman to Integer  [Easy]
 * https://leetcode.com/problems/roman-to-integer/
 * Tags: Hash Table, Math, String
 * Runtime: 3 ms | Memory: 46.3 MB | Lang: java
 * Submitted: 2026-07-17  (id 2071377764)
 */
class Solution 
{
    private static final Map<Character, Integer> ro=new HashMap<>();
    static
    {
        ro.put('I',1);
        ro.put('V',5);
        ro.put('X',10);
        ro.put('L',50);
        ro.put('C',100);
        ro.put('D',500);
        ro.put('M',1000);
    }

    public int romanToInt(String s) 
    {
        int sum=0;
        for(int i=0; i<s.length()-1; i++)
        {
            int curr=ro.get(s.charAt(i));
            int next=ro.get(s.charAt(i+1));
            if(curr<next)
                sum-=curr;
            else
                sum+=curr;
        }
        sum+=ro.get(s.charAt(s.length()-1));
        return sum;
    }
}
//hashmap was the key indeed
//made the hashmap static final so its not made again and again
//made curr and next to reduce compute time
