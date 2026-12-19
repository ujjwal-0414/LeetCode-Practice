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
        if(head == null)
            return null;
        Node temp = head;
        while(temp != null){
            Node copy = new Node(temp.val);
            copy.next = temp.next;
            temp.next = copy;
            temp = temp.next.next;
        }
        Node temp2 = head;
        while(temp2 != null){
            Node copy = temp2.next;
            if(temp2.random != null)
                copy.random = temp2.random.next;
            else
                copy.random = null;
            temp2 = temp2.next.next;
        }
        Node dummy = new Node(-1);
        Node res = dummy,temp3 = head;
        while(temp3 != null){
            res.next = temp3.next;
            temp3.next = temp3.next.next;
            res = res.next;
            temp3 = temp3.next;
        }
        return dummy.next;
    }
}