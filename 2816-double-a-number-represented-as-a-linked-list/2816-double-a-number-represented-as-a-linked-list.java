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
    static ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        while(curr != null){
            ListNode forword = curr.next;
            curr.next = prev;
             
            prev = curr;
            curr = forword;
        }
        return prev;
    }
    public ListNode doubleIt(ListNode head) {
        head = reverse(head);
        
        //ListNode dummy = new ListNode(-1);
        ListNode curr = head;
        ListNode temp = null;
        int carry = 0;

        while(curr != null){
            int value = curr.val;
            int sum = value*2+carry;
            int digit = sum%10;

            //curr.next = new ListNode(digit);
            //curr = curr.next;
            curr.val = digit;
            temp = curr;
            curr = curr.next;

            carry = sum/10;
        }

        if(curr == null && carry > 0){
            temp.next = new ListNode(carry);
        }

        

        head = reverse(head);
        return head;

    }
}