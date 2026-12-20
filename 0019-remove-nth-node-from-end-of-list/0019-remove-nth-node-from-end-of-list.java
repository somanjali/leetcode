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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int count=1;
        ListNode curr=head;
        
        while(curr.next!=null){
            curr=curr.next;
            count++;
        }
        if(n==count){
            return head.next;
        }
        
            
        
        int k=count-n;
        int x=k+1;
        int count2=1;
        ListNode curr2=head;
        while(curr2.next!=null){
            if(count2==x-1){
                curr2.next=curr2.next.next;
                break;
            }
            else{
                curr2=curr2.next;
                count2++;
            }
        }
        
   return head; }
}