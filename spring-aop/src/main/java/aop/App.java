package aop;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import services.PaymentService;

public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("config.xml");

        PaymentService paymentService =
                context.getBean("paymentService", PaymentService.class);

        paymentService.makePayment();
    }
}