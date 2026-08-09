/*
 * 21. Merge Two Sorted Lists  [Easy]
 * https://leetcode.com/problems/merge-two-sorted-lists/
 * Tags: Linked List, Recursion
 * Runtime: 0 ms | Memory: 43.8 MB | Lang: java
 * Submitted: 2026-08-05  (id 2095898041)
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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) 
    {
        ListNode dumdum=new ListNode(0);
        ListNode curr=dumdum;

        while(list1!=null && list2!=null)
        {
            if(list1.val <= list2.val)
            {
                curr.next=list1;
                list1=list1.next;
            }
            else
            {
                curr.next=list2;
                list2=list2.next;
            }
            curr=curr.next;
        }
        while(list1!=null)
        {
            curr.next=list1;
            list1=list1.next;
            curr=curr.next;
        }
        while(list2!=null)
        {
            curr.next=list2;
            list2=list2.next;
            curr=curr.next;
        }

        return dumdum.next;
    }
}
//simplest solution brooooo
//java has gc which collects extra variables
