package Autowiring_byXML.byType;

import Autowiring_byXML.byName.employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context= new ClassPathXmlApplicationContext("Autowiring_byXML_byType.xml");
        employee e1=(employee)context.getBean("e1",employee.class);
        System.out.println(e1);
    }
}
