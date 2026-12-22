package spring_jdbc_part1_dao;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {

        System.out.println("hello world");

        // Spring JDBC object --> jdbcTemplate name from bean in XML
        ApplicationContext context =
                new ClassPathXmlApplicationContext("dao_config1.xml");
        StudentDao studentDao=context.getBean("studentDao", StudentDao.class);
        Student student=context.getBean("student",Student.class);
        student.setId(1);
        student.setName("aanya");
        student.setCity("mp");
        //INSERT STATEMENT
        //int res=studentDao.insert(student);
        //UPDATE STATEMENT
        //int res=studentDao.update(student);
        //DELETE STATEMENT

        int res=studentDao.delete(student.getId());
        System.out.println("student CHANGES MADE "+ res);
    }
}