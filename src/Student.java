public class Student {
    //Setting the valueables for student class
    int student_id;
    String student_name;
    String student_department;
    double Gpa;
    int CompletedCredits;

    public Student(int student_id, String student_name, String student_department, double Gpa, int CompletedCredits) {
        this.student_id = student_id;
        this.student_name = student_name;
        this.student_department = student_department;
        this.Gpa = Gpa;
        this.CompletedCredits = CompletedCredits;
    }
    public String toString() {
        return String.format("ID: %d|Name: %-18s|Dept: %-15s|GPA: %.2f|Credits: %d",
                student_id,student_name,student_department,Gpa,CompletedCredits);
    }

}


