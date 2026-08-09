/*
 * 203. Remove Linked List Elements  [Easy]
 * https://leetcode.com/problems/remove-linked-list-elements/
 * Tags: Linked List, Recursion
 * Runtime: 1 ms | Memory: 47.2 MB | Lang: java
 * Submitted: 2026-07-15  (id 2067963455)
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
    public ListNode removeElements(ListNode head, int val) 
    {
        while(head!=null && head.val==val)
        {
            head=head.next;
        }
        if(head==null)
            return head;
        
        ListNode curr=head;

        while(curr.next!=null)
        {
            if(curr.next.val==val)
            {
                curr.next=curr.next.next;
                continue;
            }
            curr=curr.next;
        }
        return head;
    }
}
//the simplest and most genius solution that came to my head after being sleep deprived crazyyyy
