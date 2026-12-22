package Stereotype_annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import stand_alone_collections.Person;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context=new ClassPathXmlApplicationContext("stereotype_annotation.xml");
        Student student=(Student) context.getBean("student",Student.class);
        System.out.println(student);
    }
}
