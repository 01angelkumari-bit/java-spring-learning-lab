package hibernate_entity;

import jakarta.persistence.*;

import hibernate_entity.certificate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="student")
public class Student{

    //field
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name="s_name",length=100,nullable = true)
    private String name;
    @Column(name="s_college",length=100,nullable = true)
    private String college;
    private String phone;
    private String father_name;
    @OneToMany(mappedBy = "student",fetch=FetchType.LAZY,cascade =CascadeType.ALL,orphanRemoval = true )
    private List<certificate> certificates=new ArrayList<certificate>();


    @Lob
    private String about;

    public Student() {
        this.about = about;
        this.college = college;
        this.father_name = father_name;
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public String getFather_name() {
        return father_name;
    }

    public void setFather_name(String father_name) {
        this.father_name = father_name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
