/*
 * 520. Detect Capital  [Easy]
 * https://leetcode.com/problems/detect-capital/
 * Tags: String
 * Runtime: 1 ms | Memory: 41.8 MB | Lang: java
 * Submitted: 2025-07-22  (id 1707450839)
 */
class Solution 
{
    public boolean detectCapitalUse(String word) 
    {
        if(Character.isUpperCase(word.charAt(0)))
        {
            if(word.length()==1)
            return true;
            if(Character.isUpperCase(word.charAt(1)))
            {
                for(int i=2;i<word.length();i++)
                {
                    if(Character.isLowerCase(word.charAt(i)))
                    return false;
                }
                return true;
            }
            else
            {
                for(int i=2;i<word.length();i++)
                {
                    if(Character.isUpperCase(word.charAt(i)))
                    return false;
                }
                return true;
            }
        }
        else
        {
            for(int i=1;i<word.length();i++)
            {
                if(Character.isUpperCase(word.charAt(i)))
                return false;
            }
            return true;
        }
    }
}
