package services;

public class PaymentServiceImpl implements PaymentService {

    @Override
    public void makePayment() {
        System.out.println("Payment processing...");
        System.out.println("Payment successful!");
    }
}