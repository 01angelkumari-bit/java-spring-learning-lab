package collection_dtype_inject;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main
{
    public static void main(String[] args) {
        ApplicationContext context=new ClassPathXmlApplicationContext("collections_config.xml");
        emp emp1 = context.getBean("emp1", emp.class);
        System.out.println(emp1.getName());
        System.out.println(emp1.getPhone());
        System.out.println(emp1.getAddresses());
        System.out.println(emp1.getCourses());
    }

}
