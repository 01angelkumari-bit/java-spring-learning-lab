package spring_jdbc_part1_dao;

public interface StudentDao {
     int insert(Student student);
     int update(Student student);
     int delete(int id);
}