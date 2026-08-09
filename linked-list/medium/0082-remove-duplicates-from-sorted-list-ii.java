/*
 * 82. Remove Duplicates from Sorted List II  [Medium]
 * https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/
 * Tags: Linked List, Two Pointers
 * Runtime: 0 ms | Memory: 44.7 MB | Lang: java
 * Submitted: 2026-03-10  (id 1943806980)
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
    public ListNode deleteDuplicates(ListNode head) 
    {
        ListNode curr=head;
        ListNode prev=null;
        

        while(curr!=null)
        {
            if(curr.next!=null&&curr.val==curr.next.val) //base condition and null pointer exception
            {
                int val=curr.val;
                while(curr!=null&&val==curr.val)
                {
                    curr=curr.next;
                }

                if(prev!=null)
                {
                    prev.next=curr;
                }
                else
                {
                    head=curr;
                }
            }
            else
            {
                prev=curr;
                curr=curr.next;
            }
        }

        return head;
    }
}
