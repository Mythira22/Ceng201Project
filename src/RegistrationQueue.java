public class RegistrationQueue {
    private static class Node {
        RegistrationRequest request;
        Node next;

        Node(RegistrationRequest data) {
            this.request = data;
            this.next = null;
        }
    }
    private Node head; //Starting point of queue
    private Node rear; //End of queue
    private int count; //Tracker of "size" method

    public RegistrationQueue() {
        this.head = null;
        this.rear = null;
        this.count = 0;
    }

    //constructor for enqueue to make a request (O(1))
    public void enqueue(RegistrationRequest request) {
        Node newNode = new Node(request);
        if (rear == null) {
            head = rear = newNode;
        }else  {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    //dequeue methods constructor (O(1))
    public RegistrationRequest dequeue() {
        if (head == null) {
            System.out.println("Queue is empty");
            return null;
        }
        RegistrationRequest removedData = head.request;
        head = head.next;

        if (head == null) {
            rear = null;
        }
        count--;
        return removedData;
    }
    //size method (O(1))
    public int  size() {
        return count;
    }
    //O(n)
    public void printQueue() {
        if (head == null) {
            System.out.println("Queue is empty");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(current.request);
            current = current.next;
        }
    }
}
