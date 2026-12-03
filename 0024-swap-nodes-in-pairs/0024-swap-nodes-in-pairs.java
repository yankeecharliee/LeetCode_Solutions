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
class Solution {
    public ListNode swapPairs(ListNode head) {
        if(head==null||head.next==null){
            return head;
        }
        ListNode dummy=new ListNode();
        dummy.next=head;
        ListNode temp=head;
        ListNode prev=dummy;
        ListNode next=temp.next;
        while(temp!=null&&temp.next!=null){
            next=temp.next;
            temp.next=next.next;
            next.next=temp;
            prev.next=next;
            
            prev=temp;
            temp=temp.next;
        }
    return dummy.next;
    }
}