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
    public ListNode rotateRight(ListNode head, int k) {
        
        if(head==null||head.next==null||k==0){
            return head;
        }
        ListNode temp=new ListNode();
        temp=head;
        ListNode last=new ListNode();
        last=head.next;
        int size=1;
        while(temp.next!=null){
            temp=temp.next;
            size++;
        }
        k=k%size;
        for(int i=0;i<k;i++){
            temp=head;
            last=temp.next;
            while(temp.next.next!=null){
               temp=temp.next;
               last=last.next;
            }
            temp.next=null;
            last.next=head;
            head=last;
        }
        return head;
    }
}