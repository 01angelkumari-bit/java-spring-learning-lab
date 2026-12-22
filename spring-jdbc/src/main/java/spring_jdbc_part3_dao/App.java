package spring_jdbc_part3_dao;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class App {
    public static void main(String[] args) {

        System.out.println("hello world");
        // Spring JDBC object --> jdbcTemplate name from bean in XML
        //ApplicationContext context= new ClassPathXmlApplicationContext("dao_config3.xml");
        ApplicationContext context = new AnnotationConfigApplicationContext(jdbc_config.class);
        StudentDao studentDao = context.getBean("studentDao", StudentDao.class);
        //Student student=context.getBean("student",Student.class);
        //student.setId(19);
        //student.setName("aanya");
        //student.setCity("mp");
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
        List<Student> students = studentDao.getAllStudent();
        for (Student s : students) {
            System.out.println(s);
        }
    }
    }
