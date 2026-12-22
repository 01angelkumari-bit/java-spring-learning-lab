package oops;

public class Student
{
    int StudentId;
    String StudentName;
    String StudentCity;

    public void study()
    {
        System.out.println(StudentName +"is studing");

    }
    public void showDetails()
    {
        System.out.println("my name is"+StudentName);
        System.out.println("my id id:"+StudentId);
        System.out.println("i am from"+ StudentCity);
    }
    public Student()
    {
        System.out.println("creating objects");
    }
    public Student(int st)
    {
        System.out.println("parametered const.");
        StudentId=st;
        System.out.println("id="+StudentId);
    }
    public Student(int i, String StudentName)
    {
        StudentId=i;
        this.StudentName=StudentName;
    }
}
