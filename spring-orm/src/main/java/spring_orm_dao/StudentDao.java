package spring_orm_dao;

import org.springframework.orm.hibernate5.HibernateTemplate;
import spring_orm_part1.Student;

import javax.transaction.Transactional;
import java.util.List;

public class StudentDao {

    private HibernateTemplate hibernateTemplate;

    // Insert student
    @Transactional
    public int insert(Student student) {

        Integer i = (Integer) this.hibernateTemplate.save(student);

        return i;
    }

    // Get single student
    @Transactional
    public Student getStudent(int id) {

        Student student = this.hibernateTemplate.get(Student.class, id);

        return student;
    }

    @Transactional
    public List<Student> getAllStudents() {
        List<Student> students = this.hibernateTemplate.loadAll(Student.class);
        return students;
    }
    // Delete student
    @Transactional
    public void deleteStudent(int id) {

        Student student = this.hibernateTemplate.get(Student.class, id);

        if (student != null) {
            this.hibernateTemplate.delete(student);
        }
    }

    // Update student
    @Transactional
    public void updateStudent(int id, String name, String city) {

        Student student = this.hibernateTemplate.get(Student.class, id);

        if (student != null) {
            student.setS_name(name);
            student.setS_city(city);

            this.hibernateTemplate.update(student);
        }
    }
    // Getter
    @Transactional
    public HibernateTemplate getHibernateTemplate() {
        return hibernateTemplate;
    }

    // Setter
    @Transactional
    public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
        this.hibernateTemplate = hibernateTemplate;
    }
}