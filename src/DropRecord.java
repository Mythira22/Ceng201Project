public class DropRecord {
    int studentID;
    String courseCode;
    long dropTime;

    public DropRecord(int studentID, String courseCode, long dropTime) {
        this.studentID = studentID;
        this.courseCode = courseCode;
        this.dropTime = dropTime;
    }

    public String toString(){
        return "Student ID: " + studentID + "| Dropped Course: " + courseCode + "| Drop Time: " + dropTime;
    }
}
