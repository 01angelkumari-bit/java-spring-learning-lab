package collection_dtype_inject;
import java.util.*;
public class emp
{
    private String name;
    private List<String> phone;
    private Set<String> addresses;
    private Map<String, Integer> courses;

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(List<String> phone) {
        this.phone = phone;
    }

    public void setAddresses(Set<String> addresses) {
        this.addresses = addresses;
    }

    public void setCourses(Map<String, Integer> courses) {
        this.courses = courses;
    }

    public String getName() {
        return name;
    }

    public List<String> getPhone() {
        return phone;
    }

    public Set<String> getAddresses() {
        return addresses;
    }

    public Map<String, Integer> getCourses() {
        return courses;
    }

    public emp() {
        super();
        this.phone = phone;
        this.addresses = addresses;
        this.courses = courses;
        this.name = name;
    }
}