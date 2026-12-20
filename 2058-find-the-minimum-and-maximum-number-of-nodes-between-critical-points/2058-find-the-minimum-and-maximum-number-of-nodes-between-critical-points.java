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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        if(head == null) return new int[]{-1,-1};
        ListNode prev = head;
        ListNode curr = head.next;
        int i = 0; 
        List<Integer> criticalPoint = new ArrayList<>();
        while(curr != null && curr.next != null){
            if(prev.val < curr.val && curr.next.val < curr.val){
                criticalPoint.add(i);
            }
            if(prev.val > curr.val && curr.next.val > curr.val){
                criticalPoint.add(i);
            }
            prev = curr;
            curr = curr.next;
            i++;
        }

        if(criticalPoint.size() < 2) return new int[]{-1,-1};

        int minDist = Integer.MAX_VALUE;
        for(int j = 1; j<criticalPoint.size(); j++){
            minDist = Math.min(minDist, criticalPoint.get(j) - criticalPoint.get(j-1));
        }
        int maxDist = criticalPoint.get(criticalPoint.size()-1) - criticalPoint.get(0);
        return new int[]{minDist, maxDist};
    }
}