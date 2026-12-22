package primitive_dtype_inject;

public class Student
{
    private int studentId;
    private String studentName;
    private String studentAddress;

    public void setStudentId(int studentId)
    {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName)
    {
        this.studentName = studentName;
    }

    public void setStudentAddress(String studentAddress)
    {
        this.studentAddress = studentAddress;
    }

    public Student(int studentId, String studentAddress, String studentName) {
        this.studentId = studentId;
        this.studentAddress = studentAddress;
        this.studentName = studentName;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                ", studentAddress='" + studentAddress + '\'' +
                '}';
    }

    public Student()
    {
        super();//to auto generate constructor stub

    }
}
