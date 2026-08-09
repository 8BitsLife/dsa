/*
 * 412. Fizz Buzz  [Easy]
 * https://leetcode.com/problems/fizz-buzz/
 * Tags: Math, String, Simulation
 * Runtime: 2 ms | Memory: 45.1 MB | Lang: java
 * Submitted: 2025-07-31  (id 1718538568)
 */
class Solution 
{
    public List<String> fizzBuzz(int n) 
    {
        StringBuilder s=new StringBuilder();
        List<String> myList = new ArrayList<>();
        for(int i=1;i<=n;i++)
        {
            s.append(i);
            myList.add(s.toString());
            s.setLength(0);
        }
        for(int i=2;i<n;i+=3)
        {
            myList.set(i, "Fizz");
        }
        for(int i=4;i<n;i+=5)
        {
            myList.set(i, "Buzz");
        }
        for(int i=14;i<n;i+=15)
        {
            myList.set(i, "FizzBuzz");
        }
        return myList;
    }
}
