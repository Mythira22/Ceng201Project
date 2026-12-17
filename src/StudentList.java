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
     //Getmiddle methods constructor
    private Node getMiddle(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node slow = head;
        Node fast = head.next;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

     //Sorting Method(Merge Sort (Always gives the best in every scenario))
    public void sortByGPA() {
        head = mergeSort(head);
    }
    private Node mergeSort(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node mid = getMiddle(head);
        Node nextOfMiddle = mid.next;
        mid.next = null;

        Node left = mergeSort(head);
        Node right = mergeSort(nextOfMiddle);
        return sortedMerge(left , right);
    }

    //SortedMerge methods constructor
    private Node sortedMerge(Node left, Node right) {
        if (left == null) {
            return right;
        }
        if (right == null) {
            return left;
        }
        Node result;
        if (left.data.Gpa < right.data.Gpa) {
            result = left;
            result.next = sortedMerge(left.next, right);
        }else {
            result = right;
            result.next = sortedMerge(left, right.next);
        }
        return result;
    }


}
