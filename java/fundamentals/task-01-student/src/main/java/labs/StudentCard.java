package labs;
public class StudentCard implements StudentInfo {
    private String studentId;
    private int group;
    public StudentCard(String studentId, int group) {
        this.studentId = studentId;
        this.group = group;
    }
    public String getStudentId() {
        return studentId;
    }
    public int getGroup() {
        return group;
    }
    public static StudentCard me() {
        return new StudentCard("72786-Rudzenia", 6);
    }
}
