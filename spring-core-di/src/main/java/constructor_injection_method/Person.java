package constructor_injection_method;

public class Person
{
    private String name;
    private int person_id;
    public Person(String name,int person_id)
    {
        this.name=name;
        this.person_id=person_id;
    }

    @Override
    public String toString()
    {
        return "person{" +
                "name='" + name + '\'' +
                ", person_id=" + person_id +
                '}';
    }
}
