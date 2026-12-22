package spring_jdbc_part2_dao;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;

import java.sql.ResultSet;
import java.sql.SQLException;

public class RowMapperImp implements RowMapper<App.Student>
{
    //since we are implementing rowmapper class that is predefined
    //so we need to override the method of the class to show abstraction

    @Nullable
    @Override
    public App.Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        App.Student student=new App.Student();
        student.setId(rs.getInt(1));
        student.setName(rs.getString(2));
        student.setCity(rs.getString(3));
        return student;
    }
}
