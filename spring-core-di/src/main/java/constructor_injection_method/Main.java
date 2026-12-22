package constructor_injection_method;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main
{
    public static void main(String[] args) {
        ApplicationContext context=new ClassPathXmlApplicationContext("constructor_config.xml");
        Person person1=(Person)  context.getBean("person1");
        System.out.println(person1);
    }
}
