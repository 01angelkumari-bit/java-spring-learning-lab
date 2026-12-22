package oops;

public class demo
{
    public static void main(String[] args) {
        //now create object of student class
        Student s1;
        s1 = new Student();
        s1.StudentCity = "delhi";
        s1.StudentId = 13;
        s1.StudentName = "radha";
        s1.study();
        Student s2=new Student(34);
        truck t1=new truck();
        t1.setModel("bmw");
        t1.setColour("blue");


    }
}
