/*
 * 2299. Strong Password Checker II  [Easy]
 * https://leetcode.com/problems/strong-password-checker-ii/
 * Tags: String
 * Runtime: 1 ms | Memory: 41.5 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737884555)
 */
class Solution 
{
    public boolean strongPasswordCheckerII(String password) 
    {
        if(password.length()<8)
        return false;
        for(int i=0;i<password.length()-1;i++)
        {
            if(password.charAt(i)==password.charAt(i+1))
            return false;
        }
        boolean up=false;
        boolean lo=false;
        boolean dig=false;
        boolean sp=false;
        for(int i=0;i<password.length();i++)
        {
            char ch=password.charAt(i);
            if(Character.isUpperCase(ch))
            up=true;
            else if(Character.isLowerCase(ch))
            lo=true;
            else if(Character.isDigit(ch))
            dig=true;
            else if("!@#$%^&*()-+".indexOf(ch)>-1)
            sp=true;
        }

        if(up&&lo&&dig&&sp)
        return true;
        else
        return false;
    }
}//100th
