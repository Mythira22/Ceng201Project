public class RegistrationRequest {
    int StudentID;
    String CourseCode;
    long requestTime;

    public RegistrationRequest(int StudentID, String CourseCode, long requestTime) {
        this.StudentID = StudentID;
        this.CourseCode = CourseCode;
        this.requestTime = requestTime;
    }
    //toString method for easier printing in main class
    public String toString() {
        return "Student ID: " + StudentID + " | Course: " + CourseCode + " | Request Time: " + requestTime;
    }

}
