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
    public void reorderList(ListNode head) {

        //finding the middle point
        ListNode s=head,f=head;
        while( f.next != null && f.next.next != null ){
            s = s.next;
            f = f.next.next;
        }
        //swap the second half
        ListNode prev = null , current = s.next ; 
        s.next = null;
        while(current != null ){
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        //arranging the 2 list
        for(ListNode a = head , b = prev ; b != null;){
            ListNode an = a.next , bn = b.next;

            a.next = b;
            b.next = an;

            a = an;
            b = bn;

        }
        
    }
}
