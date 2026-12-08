/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int d) {
        this.data = d;
        this.next = null;
    }
}*/

class Solution {
    Node deleteNode(Node head, int x) {
        // code here
        if(head==null){
            return null;
        }
        if(x==1){
            Node temp=head;
            head=head.next;
            return head;
        }
        int cnt=0;
        Node prev=null;
        Node temp=head;
        while(temp!=null){
            cnt++;
            if(cnt==x){
                prev.next=prev.next.next;
                break;
            }
            prev=temp;
            temp=temp.next;
        }
        return head;
    }
}