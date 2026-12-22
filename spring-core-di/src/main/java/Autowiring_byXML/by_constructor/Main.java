package Autowiring_byXML.by_constructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context= new ClassPathXmlApplicationContext("Autowiring_byAnnotation.xml");
        employee e1=(employee)context.getBean("e1", employee.class);
        System.out.println(e1);
    }
}
