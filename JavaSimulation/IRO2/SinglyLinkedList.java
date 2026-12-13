class Node {
    String data;
    Node next;

    Node(String data) { this.data = data; this.next = null; }
}
public class SinglyLinkedList {
    public static void main(String[] args) {
        Node head = null;
        head = insert(head, "Steven");
        head = insert(head, "Payapaya");
        retrieve(head);
            
        head = insert(head, "Pagulong");
        retrieve(head);
    }
    // Trigger only converts to uppercase 
    static String trigger(String data) {
        return data.toUpperCase();
    }
    //
    static Node insert(Node head, String value) {
        value = trigger(value); // convert to uppercase
        Node newNode = new Node(value); 
        if (head == null) return newNode;
        
        Node t = head;
        while (t.next != null) t = t.next;
        t.next = newNode;
        return head;
    }
    // Delete first node
    static Node delete(Node head) {
        return head == null ? null : head.next;
    }
    // Display all existing data
    static void retrieve (Node head) {
        for (Node t = head; t != null; t = t.next)
            System.out.print(t.data + " -> ");
        System.out.println("null");
    }
}
