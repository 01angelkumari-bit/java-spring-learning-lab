package Spring_config_without_xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class main {
    public static void main(String[] args) {
        ApplicationContext context=new AnnotationConfigApplicationContext(java_config.class);
        student s1=context.getBean("first student",student.class);
        System.out.println( s1);
        s1.study();
    }
}
