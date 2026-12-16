import org.w3c.dom.Node;

public class Main {
    public static void main(String[] args) {
        StudentList studentList = new StudentList();

        studentList.addStudent(new Student(101, "Hal Jordan", "Pilotage", 0.7));
        studentList.addStudent(new Student(102, "John Stewart", "Architecture", 3.4));
        studentList.addStudent(new Student(103, "Guy Gardner", "P.E", 1.3));
        studentList.addStudent(new Student(104, "Bruce Wayne", "Software Eng.", 4.0));
        studentList.addStudent(new Student(105, "Richard Grayson", "P.E", 2.8));

        //Prints the output before any changes
        System.out.println("-----Student List (First)-----");
        studentList.printList();
        System.out.println("");


        //Prints after removing
        boolean removed = studentList.removeStudent(103);
        System.out.println("\n--- Removing Student ID 103 ---");
        System.out.println("");
        System.out.println("-----Student List (Second)-----");
        System.out.println("");
        studentList.printList();

        // Search for a student
        System.out.println("");
        System.out.println("--- Searching Student ID 101 ---");
        Student found = studentList.findStudent(101);
        System.out.println("");
        if (found != null) {
            System.out.println("Student found : " + found.student_name + "|" + found.student_department);
        } else {
            System.out.println("Student not found");
        }

        // Final list
        System.out.println("\n=== Final Student List ===");
        System.out.println("");
        studentList.printList();
        System.out.println("");

        //Register Test
        System.out.println("---Registration Area---");
        System.out.println("");
        RegistrationQueue queue = new RegistrationQueue();

        queue.enqueue(new RegistrationRequest(101,"PHY101 ",System.currentTimeMillis()));
        queue.enqueue(new RegistrationRequest(101,"MAT101 ",System.currentTimeMillis()));
        queue.enqueue(new RegistrationRequest(102,"PHY101 ",System.currentTimeMillis()));
        queue.enqueue(new RegistrationRequest(102,"MAT102 ",System.currentTimeMillis()));
        queue.enqueue(new RegistrationRequest(103,"CHEM101",System.currentTimeMillis()));
        queue.enqueue(new RegistrationRequest(103,"MAT101 ",System.currentTimeMillis()));
        queue.enqueue(new RegistrationRequest(104,"SENG101",System.currentTimeMillis()));
        queue.enqueue(new RegistrationRequest(104,"CENG101",System.currentTimeMillis()));

        System.out.println("-----Registration Queue ----- (Queue Size: " + queue.size() +")");
        queue.printQueue();
        System.out.println("");

        //Dequeue 3 requests
        System.out.println("-----Processing 3 Requests-----");
        System.out.println("Processed: " + queue.dequeue());
        System.out.println("Processed: " + queue.dequeue());
        System.out.println("Processed: " + queue.dequeue());
        System.out.println("");

        //After the dequeues
        System.out.println("-----Remaining Queue ----- (Queue Size: " + queue.size() +")");
        queue.printQueue();

        //Course Dropping Test
        System.out.println("");
        System.out.println("-----Course Drop Area-----");
        System.out.println("");

        DropStack stack = new DropStack();
         //5 records for course drop
        stack.push(new DropRecord(101,"PHY101 ",System.currentTimeMillis()));
        stack.push(new DropRecord(101,"MAT101 ",System.currentTimeMillis()));
        stack.push(new DropRecord(102,"MAT102 ",System.currentTimeMillis()));
        stack.push(new DropRecord(103,"CHEM101",System.currentTimeMillis()));
        stack.push(new DropRecord(104,"Seng101",System.currentTimeMillis()));

        //Stack after course drops
        System.out.println("---Initial Drop Stack ---");
        stack.printStack();
        System.out.println("");

        //Latest course picked
        System.out.println("Most recent drop: " + stack.peek());
        System.out.println("");

        //Popping 2 records
        System.out.println("-----Popping 2 Records-----");
        System.out.println("Popped : " + stack.pop());
        System.out.println("Popped : " + stack.pop());
        System.out.println("");

        //Final stack after popping
        System.out.println("---Final Drop Stack---");
        stack.printStack();


    }

}
