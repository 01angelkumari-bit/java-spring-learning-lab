package life_cycle_method_by_interface;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        AbstractApplicationContext context= new ClassPathXmlApplicationContext("life_cycle_byInterface.xml");
        context.registerShutdownHook();
        pepsi p1= (pepsi) context.getBean("p1");
        System.out.println(p1);
        System.out.println("++++++++++++");


    }
}
