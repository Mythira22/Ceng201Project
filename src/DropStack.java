public class DropStack {
    private static class Node {
        DropRecord data;
        Node next;

        Node(DropRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head; //top of the node (Last added node)

    public DropStack() {
        this.head = null;
    }
    //Push methods constructor
    public void push(DropRecord data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }
    public DropRecord pop() {
        if (head == null) {
            System.out.println("Stack is empty.Nothing to pop");
            return null;
        }
        DropRecord poppedData = head.data; // using popppedData for easier read
        head = head.next;
        return poppedData;
    }
    //Lets you see the top node without popping the node
    public DropRecord peek() {
        if (head == null) {
            System.out.println("Stack is empty.Nothing to peek");
        }
        return head.data;
    }
    //Print Stack Method (Prints all nodes from top to bottom)
    public void printStack() {
        if (head == null) {
            System.out.println("Stack is empty.");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
