public class StudentList {
    //Making the node for linked list
    private static class Node {
        Student data;
        Node next;
        Node(Student data) {
            this.data = data;
            this.next = null;
        }
    }
    private Node head;

    //Set the head null
    public StudentList() {
        this.head = null;
    }

    // AddStudent method
    public void addStudent(Student s) {
        Node newNode = new Node(s);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head; //making current node head
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // remove student method constructor
    public boolean removeStudent(int id) {
        if (head == null) {
            return false;
        }
        if (head.data.student_id == id) {
            head = head.next;
            return true;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.data.student_id == id) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    //constructing the find student method
    public Student findStudent(int id) {
        Node current = head;
        while (current != null) {
            if (current.data.student_id == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    //Print method
     public void printList() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
     }
}
