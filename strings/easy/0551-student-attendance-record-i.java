/*
 * 551. Student Attendance Record I  [Easy]
 * https://leetcode.com/problems/student-attendance-record-i/
 * Tags: String
 * Runtime: 0 ms | Memory: 42.1 MB | Lang: java
 * Submitted: 2025-07-31  (id 1718621673)
 */
class Solution 
{
    public boolean checkRecord(String s) 
    {
        if(s.contains("LLL"))
        return false;
        if(s.indexOf("A")!=s.lastIndexOf("A"))
        return false;
        return true;
    }
}
