package oops;

public class truck extends vehicle
{

    public void setColour(String colour) {
        this.colour=colour;
    }


    public void setModel(String model) {
        this.model=model;
        System.out.println("model name="+model);
    }

}
