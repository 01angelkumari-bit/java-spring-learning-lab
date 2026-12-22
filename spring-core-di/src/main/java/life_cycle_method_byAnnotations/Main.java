package life_cycle_method_byAnnotations;

import life_cycle_method_byAnnotations.Study;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        AbstractApplicationContext context= new ClassPathXmlApplicationContext("life_cycle_method_byAnnotation.xml");
        context.registerShutdownHook();
        Study s1= (Study) context.getBean("s1");
        System.out.println(s1);
        System.out.println("++++++++++++");
    }
}
