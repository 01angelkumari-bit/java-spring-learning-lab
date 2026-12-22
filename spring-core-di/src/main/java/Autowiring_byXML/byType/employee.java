package Autowiring_byXML.byType;

import Autowiring_byXML.byName.Address;

public class employee {
    private Address a1;

    public Address getA1() {
        return a1;
    }

    public void setA1(Address a1) {
        this.a1 = a1;
    }

    @Override
    public String toString() {
        return "employee{" +
                "a1=" + a1 +
                '}';
    }

    public employee() {
        System.out.println("hi");
    }
}
