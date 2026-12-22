package spring_jdbc_part2_dao;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;

public class StudentDaoImp implements StudentDao {

    @Override
    public int insert(App.Student student){
        String query =
                "insert into student(id,name,city) values(?,?,?)";
        int res = this.jdbcTemplate.update(
                query,
                student.getId(),
                student.getName(),
                student.getCity()
        );

        return res;
    }
    @Override
    public int delete(int id){
        String query="delete from student where id=?";
        int res=jdbcTemplate.update(query,id);
        return res;
    }

    @Override
    public App.Student getStudent(int id) {
        //selecting single styudent data
        String query="select * from student where id=?";
        RowMapper<App.Student> rowMapper=new RowMapperImp();
        App.Student student=this.jdbcTemplate.queryForObject(query,rowMapper,id);
        return student;
    }
    @Override
    public List<App.Student> getAllStudent(){
        //selecting multiple rows
        String query="select * from student";
        List<App.Student> students=this.jdbcTemplate.query(query,new RowMapperImp());
        return students;
    }

    @Override
    public int update(App.Student student){
        String query="update student set name=? ,city=? where id=?";
        int res=jdbcTemplate.update(query,student.getName(),student.getCity(),student.getId());
        return res;

    }
    private JdbcTemplate jdbcTemplate;

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


}
