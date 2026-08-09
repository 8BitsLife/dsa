/*
 * 824. Goat Latin  [Easy]
 * https://leetcode.com/problems/goat-latin/
 * Tags: String
 * Runtime: 1 ms | Memory: 42.1 MB | Lang: java
 * Submitted: 2025-08-23  (id 1745102568)
 */
class Solution 
{
    public String toGoatLatin(String sentence) 
    {
        StringBuilder sb = new StringBuilder(); 
        String a[]=sentence.split(" ");

        for(int i=0;i<a.length;i++)
        {
            char ch=a[i].charAt(0);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
            {
                sb.append(a[i]).append("ma");
            }
            else
            {
                sb.append(a[i].substring(1)).append(a[i].charAt(0)).append("ma");
            }
            for(int j=0;j<i+1;j++)
            {
                sb.append("a");
            }
            sb.append(" ");
        }
        return sb.toString().trim();
    }
}
