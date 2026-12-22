package spring_jdbc_part3_dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;

public class StudentDaoImp implements StudentDao {

    private JdbcTemplate jdbcTemplate;

    @Override
    public int insert(Student student) {

        String query =
                "insert into student(id,name,city) values(?,?,?)";

        int res = jdbcTemplate.update(
                query,
                student.getId(),
                student.getName(),
                student.getCity()
        );

        return res;
    }

    @Override
    public int delete(int id) {

        String query = "delete from student where id=?";

        return jdbcTemplate.update(query, id);
    }

    @Override
    public Student getStudent(int id) {

        String query = "select * from student where id=?";

        RowMapper<Student> rowMapper = new RowMapperImp();

        Student student =
                jdbcTemplate.queryForObject(query, rowMapper, id);

        return student;
    }

    @Override
    public List<Student> getAllStudent() {

        String query = "select * from student";

        List<Student> students =
                jdbcTemplate.query(query, new RowMapperImp());

        return students;
    }

    @Override
    public int update(Student student) {

        String query =
                "update student set name=?, city=? where id=?";

        return jdbcTemplate.update(
                query,
                student.getName(),
                student.getCity(),
                student.getId()
        );
    }

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
}