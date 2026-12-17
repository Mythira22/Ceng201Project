public class UniversitySim {
    public static void main(String[] args) {
        UniversitySystem system = new UniversitySystem();

        //Adding 10 students
        system.addStudent(new Student(101,"Richard","Software Eng.",2.8,60));
        system.addStudent(new Student(102,"Bruce","Computer Eng.",4.0,42));
        system.addStudent(new Student(103,"Guy","Aeronautics Eng.",2.6,18));
        system.addStudent(new Student(104,"Hal","Space Eng.",1.7,27));
        system.addStudent(new Student(105,"John","Electric & Electronic Eng.",3.0,39));
        system.addStudent(new Student(106,"Clark","Math eng",1.1,10));
        system.addStudent(new Student(107,"Diana","P.E",3.9,23));
        system.addStudent(new Student(108,"J'onn","Math",1.2,35));
        system.addStudent(new Student(109,"Oliver","Physics",0.8,53));
        system.addStudent(new Student(110,"Selina","Biology",3.2,7));

        //5 course registers
        system.addRegistrationRequest(new RegistrationRequest(101,"Seng211",System.currentTimeMillis()));
        system.addRegistrationRequest(new RegistrationRequest(102,"Ceng403",System.currentTimeMillis()));
        system.addRegistrationRequest(new RegistrationRequest(103,"Phy202",System.currentTimeMillis()));
        system.addRegistrationRequest(new RegistrationRequest(104,"Phy202",System.currentTimeMillis()));
        system.addRegistrationRequest(new RegistrationRequest(105,"Eeng301",System.currentTimeMillis()));


        //2 course drops
        system.addDropRecord( new DropRecord(101,"Seng211",System.currentTimeMillis()));
        system.addDropRecord(new DropRecord(102,"Phy202",System.currentTimeMillis()));

        system.printSystemState();
        //Processes 3 requests
        System.out.println("--- Processing 3 Registration Requests ---");
        system.processRegistrationRequest();
        system.processRegistrationRequest();
        system.processRegistrationRequest();

        //prints final version of system
        System.out.println("========== Final System State ==========");
        System.out.println("");
        system.printSystemState();

        //Sorting students pby gpa
        System.out.println("--- Sorting Students By Gpa ---");
        System.out.println("");
        system.sortStudentsByGpa();
        system.printStudents();

        //Final state of queue and stack
        system.printRegistrationQueue();
        system.printDropStack();



    }
}
