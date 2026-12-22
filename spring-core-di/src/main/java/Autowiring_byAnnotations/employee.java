package Autowiring_byAnnotations;

import Autowiring_byAnnotations.Address;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class employee {
    //@autowire can be used here also
    private Address a1;

    public Address getA1() {
        return a1;
    }
    //@autowire can be used here
    @Autowired
    @Qualifier("a1")
    public void setA1(Address a1) {
        this.a1 = a1;
    }

    @Override
    public String toString() {
        return "employee{" +
                "a1=" + a1 +
                '}';
    }

    public employee(Address a1) {
        this.a1 = a1;
    }
}
