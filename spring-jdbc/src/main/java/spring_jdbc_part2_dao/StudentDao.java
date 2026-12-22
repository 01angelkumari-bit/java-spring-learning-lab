package spring_jdbc_part2_dao;

import java.util.List;

public interface StudentDao {

     int insert(App.Student student);

     int update(App.Student student);

     int delete(int id);

     App.Student getStudent(int id);
     List<App.Student> getAllStudent();
}