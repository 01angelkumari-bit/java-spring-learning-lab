package oops;

public class vehicle
{
    String colour;
    String model;
    int price;

    public void setColour(String colour) {
        this.colour = colour;
    }

    public void setModel(String model) {
        this.model = model;
    }
    public void setPrice(int price){
        this.price=price;
    }
    public void run()
    {
        System.out.println("vehicle may run on petrol or diasel");
    }
    public void speed()
    {
        System.out.println("it has a spped");
    }
}
