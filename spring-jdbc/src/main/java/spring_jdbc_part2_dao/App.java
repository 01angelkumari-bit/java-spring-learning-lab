package spring_jdbc_part2_dao;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

public class App {
    public static void main(String[] args) {

        System.out.println("hello world");

        // Spring JDBC object --> jdbcTemplate name from bean in XML
        ApplicationContext context =
                new ClassPathXmlApplicationContext("dao_config2.xml");
        StudentDao studentDao=context.getBean("studentDao", StudentDao.class);
        Student student=context.getBean("student",Student.class);
        student.setId(19);
        student.setName("aanya");
        student.setCity("mp");
        //INSERT STATEMENT
        //int res=studentDao.insert(student);
        //UPDATE STATEMENT
        //int res=studentDao.update(student);
        //DELETE STATEMENT
        //int res=studentDao.delete(student.getId());
        //System.out.println("student CHANGES MADE "+ res);
        //row mapper k aage ke topics
        //Student student = studentDao.getStudent(19);
        //System.out.println(student);
        //row ampper multiple rows fetching
        List<Student> students=studentDao.getAllStudent();
        for(Student s:students){
            System.out.println(s);
        }

    }

    public static class Student {
        private int id;

        private String name;
        private String city;

        public Student() {
            super();
        }

        public Student(String city, int id, String name) {
            super();
            this.city = city;
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return "Student{" +
                    "city='" + city + '\'' +
                    ", id=" + id +
                    ", name='" + name + '\'' +
                    '}';
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}