package spring_jdbc_part3_dao;

import java.util.List;

public interface StudentDao {

     int insert(Student student);

     int update(Student student);

     int delete(int id);

     Student getStudent(int id);

     List<Student> getAllStudent();
}