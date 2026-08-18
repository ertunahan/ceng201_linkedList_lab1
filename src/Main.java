public class Main {
    public static void  main (String [] args) {
        Node ceng201 = new Node(201);
        Node ceng202 = new Node(202);
        ceng201.next = ceng202;
        System.out.println(ceng201.data);
        System.out.println(ceng202.data);
        Node ceng203 = new Node(203);
        ceng202.next = ceng203;
        System.out.println(ceng203.data);
        LinkedList myLinkedList = new LinkedList(ceng201);
    }
}