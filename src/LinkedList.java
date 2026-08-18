public class LinkedList {
    Node head;
    Node tail;
    LinkedList(Node head){
        this.head=head;
        this.tail=tail;
    }
    public void nodeekle(int data){
        Node newnode = new Node(data);
        if(head == null) {
            head = newnode;
            tail = newnode;
        }
        else{
            tail.next=newnode;
            tail=newnode;
        }
    }
}