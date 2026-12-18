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
    public ListNode partition(ListNode head, int x) {
        ListNode lesserHead = new ListNode(-1);
        ListNode lesserTail = lesserHead;
        ListNode graterHead = new ListNode(-1);
        ListNode graterTail = graterHead;

        ListNode temp = head;

        while(temp != null){
            if(temp.val < x){
                ListNode nodeToInsert = temp;
                temp = temp.next;
                nodeToInsert.next = null;
                lesserTail.next = nodeToInsert;
                lesserTail = nodeToInsert;
            }else{
                ListNode nodeToInsert = temp;
                temp = temp.next;
                nodeToInsert.next = null;
                graterTail.next = nodeToInsert;
                graterTail = nodeToInsert;
            }
        }
        lesserTail.next = graterHead.next;
        graterTail.next = null;
        head = lesserHead.next;
        return head;
    }
}