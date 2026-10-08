public class LinkedList {
    Node head;

    public class Node {
        Node next;
        int data;

        public Node(int data) {
            this.data = data;
        }

        public void add(Node nextNode) {
            this.next = nextNode;
        }
    }
    
    public void append(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.add(newNode);
    }

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        // Appending values
        list.append(5);
        list.append(10);
        list.append(15);
        list.append(20);

        // Printing the result
        System.out.print("Linked List: ");
        list.printList(); 
    }

    
}