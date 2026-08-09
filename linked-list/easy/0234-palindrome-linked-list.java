/*
 * 234. Palindrome Linked List  [Easy]
 * https://leetcode.com/problems/palindrome-linked-list/
 * Tags: Linked List, Two Pointers, Stack, Recursion
 * Runtime: 10 ms | Memory: 92.2 MB | Lang: java
 * Submitted: 2026-07-15  (id 2067971945)
 */
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution 
{
    public boolean isPalindrome(ListNode head) 
    {
        if(head==null)
            return true;
        if(head.next==null)
            return true;
        Stack<Integer> stack=new Stack<>();
        ListNode curr=head;
        int count=0;
        while(curr!=null)
        {
            curr=curr.next;
            count++;
        }
        curr=head;
        if(count%2==1)
        {
            for(int i=0; i<count; i++)
            {
                if(i<count/2)
                {
                    stack.push(curr.val);
                }
                else if(i>count/2)
                {
                    int top=stack.pop();
                    if(curr.val!=top)
                        return false;
                }
                curr=curr.next;
            }
        }
        else
        {
            for(int i=0; i<count; i++)
            {
                if(i<count/2)
                {
                    stack.push(curr.val);
                }
                else if(i>=count/2)
                {
                    int top=stack.pop();
                    if(curr.val!=top)
                        return false;
                }
                curr=curr.next;
            }
        }
        return stack.isEmpty();
    }
}
//jyada bada hogya easy ke liye
