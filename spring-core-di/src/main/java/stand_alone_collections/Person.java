package stand_alone_collections;

import java.util.HashMap;
import java.util.List;

public class Person {
    private List<String> friends;
    private HashMap<String,Integer> course;

    public Person(HashMap<String, Integer> course, List<String> friends) {
        this.course = course;
        this.friends = friends;
    }
    public Person() {
    }

    public List<String> getFriends() {
        return friends;
    }

    public void setFriends(List<String> friends) {
        this.friends = friends;
    }

    public HashMap<String, Integer> getCourse() {
        return course;
    }

    public void setCourse(HashMap<String, Integer> course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return "Person{" +
                "course=" + course +
                ", friends=" + friends +
                '}';
    }
}
