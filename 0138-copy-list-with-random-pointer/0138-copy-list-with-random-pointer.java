/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head == null) return null;

        Node temp = head;
        while(temp != null){
            Node cloneNode = new Node(temp.val);
            cloneNode.next = temp.next;
            temp.next = cloneNode;
            temp = cloneNode.next;
        }

        temp = head;
        while(temp != null){
            Node oldNode = temp;
            Node newNode = temp.next;

            if(oldNode.random != null){
                newNode.random = oldNode.random.next;
            }

            temp = newNode.next;
        }

        temp = head;

        Node ansHead = temp.next;
        while(temp != null){
            Node oldNode = temp;
            Node newNode = temp.next;

            oldNode.next = newNode.next;
            if(newNode.next != null){
                newNode.next = newNode.next.next;
            } 
            temp = temp.next;
        }
        return ansHead;
        
    }
}