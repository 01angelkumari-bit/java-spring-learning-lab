package stand_alone_collections;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context=new ClassPathXmlApplicationContext("stand_alone_collection.xml");
        Person p1=(Person) context.getBean("p1");
        Person c1=(Person) context.getBean("c1");
        System.out.println("--inside main function--");
        System.out.println("my best friends are:");
        System.out.println(p1);
        System.out.println(p1.getFriends().getClass().getName());
        System.out.println("------------------------");
        System.out.println("fees structure of the courses are:");
        System.out.println(c1);
        System.out.println(c1.getFriends().getClass().getName());

    }
}
