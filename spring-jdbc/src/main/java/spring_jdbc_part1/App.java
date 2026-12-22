package spring_jdbc_part1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class App {
    public static void main(String[] args) {

        System.out.println("hello world");

        // Spring JDBC object --> jdbcTemplate name from bean in XML
        ApplicationContext context =
                new ClassPathXmlApplicationContext("config.xml");

        JdbcTemplate jdbc =
                context.getBean("jdbcTemplate", JdbcTemplate.class);

        // insert query
        String query =
                "insert into student(id,name,city) values(?,?,?)";

        // fire query

        int result= jdbc.update(query, 51, "khushi", "siwan ");
        System.out.println("number of row inserted "+result);
    }
}