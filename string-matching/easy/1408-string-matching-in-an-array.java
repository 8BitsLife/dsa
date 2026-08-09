/*
 * 1408. String Matching in an Array  [Easy]
 * https://leetcode.com/problems/string-matching-in-an-array/
 * Tags: Array, String, String Matching
 * Runtime: 4 ms | Memory: 44.8 MB | Lang: java
 * Submitted: 2025-07-27  (id 1713240117)
 */
class Solution 
{
    public List<String> stringMatching(String[] words) 
    {
        StringBuilder str=new StringBuilder();
        String newstr="";
        for(int i=0;i<words.length;i++)
        str.append(words[i]).append("_");
        List<String> sub = new ArrayList<>();
        for(int i=0;i<words.length;i++)
        {
            newstr=str.toString().replace(words[i],"");
            if((str.length()-words[i].length())>newstr.length())
            sub.add(words[i]);
        }
        return sub;
    }
}
