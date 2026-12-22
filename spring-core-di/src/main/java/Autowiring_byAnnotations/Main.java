package Autowiring_byAnnotations;

import Autowiring_byAnnotations.employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context= new ClassPathXmlApplicationContext("Autowiring_byAnnotation.xml");
        Autowiring_byAnnotations.employee e1=(Autowiring_byAnnotations.employee)context.getBean("e1", employee.class);
        System.out.println(e1);
    }
}
