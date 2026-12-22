package Stereotype_annotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class Student {
    @Value("Angel kuamri")
    public String studentName;
    @Value("muzzfarpur")
    public String city;
    @Value("#{mapping}")
    public Map<String,String> course;

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    @Override
    public String toString() {
        return "Student{" +
                "city='" + city + '\'' +
                ", studentName='" + studentName + '\'' +
                ", course=" + course +
                '}';
    }

    public Student(){
        System.out.println("entering constructor");
    }
}
