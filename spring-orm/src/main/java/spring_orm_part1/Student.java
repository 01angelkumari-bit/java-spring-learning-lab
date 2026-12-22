package spring_orm_part1;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity
@Table(name="student_details")
public class Student {

    @Id
    @Column(name="id")
    private int id;
    private String s_name;
    private String s_city;
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", s_name='" + s_name + '\'' +
                ", s_city='" + s_city + '\'' +
                '}';
    }

    public Student() {
        this.id = id;
        this.s_city = s_city;
        this.s_name = s_name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getS_city() {
        return s_city;
    }

    public void setS_city(String s_city) {
        this.s_city = s_city;
    }

    public String getS_name() {
        return s_name;
    }

    public void setS_name(String s_name) {
        this.s_name = s_name;
    }


}
