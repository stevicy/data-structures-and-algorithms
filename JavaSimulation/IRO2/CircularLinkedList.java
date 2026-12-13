class Node {
    String data;
    Node next;

    Node(String data) {
        this.data = data;
        this.next = null;
    }
}
public class CircularLinkedList {
    public static void main(String[] args) {

        Node n1 = insert("car 1");
        Node n2 = insert("car 2");
        Node n3 = insert("car 3");

        // Manual Linking (The Circle)
        n1.next = n2;
        n2.next = n3;
        n3.next = n1; 

        // Printing logic
        Node temp = n1;
        int count = 1;
        
        while (count <= 6) {
            // Using your trigger method for the uppercase output
            System.out.print(trigger(temp) + " -> ");
            
            if (temp == n3) {
                System.out.print("(BACK AGAIN) -> ");
            }      
            temp = temp.next;
            count++;
        }
        System.out.println("null");
    }
    // Creating and returning new node in every data given
    static Node insert(String data) {
        Node newNode = new Node(data);
        return newNode;
    }
    // Trigger method converting to uppercase the data
    static String trigger(Node node) {
        if (node == null) return "";
        return node.data.toUpperCase();
    }
}