public class UniversitySystem {
    private StudentList studentList;
    private RegistrationQueue registrationQueue;
    private DropStack dropStack;

    public UniversitySystem() {
        this.studentList = new StudentList();
        this.registrationQueue = new RegistrationQueue();
        this.dropStack = new DropStack();
    }

    public void addStudent(Student student) {
        studentList.addStudent(student);
    }

    public void addRegistrationRequest(RegistrationRequest registrationRequest) {
        registrationQueue.enqueue(registrationRequest);
    }

    public void addDropRecord(DropRecord record) {
        dropStack.push(record);
    }

    public void sortStudentsByGpa(){
        studentList.sortByGPA();
    }

    public void processRegistrationRequest() {
        RegistrationRequest register = registrationQueue.dequeue();
        if (register == null) {
            System.out.println("Registration Queue is empty");
            return;
        }

        Student student = studentList.findStudent(register.StudentID);
        if (student != null) {
            System.out.println("Student found, ID: " + register.StudentID + "| Registered Course: " + register.CourseCode);
        } else {
            System.out.println("Warning! ID: " + register.StudentID + " not found in " + register.CourseCode);
        }
    }
    //Linked List Printing
    public void printStudents(){
        System.out.println("---Registered Students---");
        studentList.printList();
    }
    //Queue Printing
    public void printRegistrationQueue(){
        System.out.println("---Pending Course Requests---");
        registrationQueue.printQueue();
    }
    //Stack printing
    public void printDropStack(){
        System.out.println("---Course Drops---");
        dropStack.printStack();
    }
    public void printSortedGpa(){
        System.out.println("---Sorted Gpa---");
        studentList.sortByGPA();
    }
    public void printSystemState(){
        System.out.println("========== System State ==========");
        System.out.println("");
        printStudents();
        System.out.println("");
        printRegistrationQueue();
        System.out.println("");
        printDropStack();
        System.out.println("");
        System.out.println("==================================");
    }


}
