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
    public ListNode deleteDuplicates(ListNode head) {
         ListNode temp=new ListNode();
        ListNode prev=new ListNode();
        ListNode aageka=new ListNode();
        if(head==null||head.next==null){
            return head;
        }
        temp=head;
        aageka=temp.next;
        while(temp.next!=null){
            if(temp.val==aageka.val){
                temp.next=aageka.next;
               aageka=aageka.next;
                
            }
            else{
                temp=temp.next;
                aageka=aageka.next;
            }
            
        }
        return head;
    }
}