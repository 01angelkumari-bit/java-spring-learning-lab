package primitive_dtype_inject;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("config.xml");
        Student student = context.getBean("student1", Student.class);

        System.out.println(student);
    }
}