package spring_jdbc_part1_dao;
import org.springframework.jdbc.core.JdbcTemplate;

public class StudentDaoImp implements StudentDao{

    @Override
    public int insert(Student student){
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
    public int update(Student student){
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
