package life_cycle_method_by_interface;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class pepsi implements InitializingBean, DisposableBean
{
    private double price;

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "pepsi{" +
                "price=" + price +
                '}';
    }

    public pepsi(double price) {
        super();
        this.price = price;
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("implementing initializATION METHOD USING INTERFACE ");
    }
    public void destroy() throws Exception{
        System.out.println("destroy method using interface");
    }
}
