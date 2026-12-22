package spring_jdbc_part3_dao;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

//ab xml nhi h to, sara configratioon yha hoga
//config...annotation use
@Configuration
public class jdbc_config {
    //all beans will be declared here
    @Bean("ds")
    public DriverManagerDataSource getDataSource(){
        DriverManagerDataSource ds =new DriverManagerDataSource();
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setUrl("jdbc:mysql://localhost:3306/YOUR_DATABASE");
        ds.setUsername(System.getenv().getOrDefault("DB_USERNAME", "YOUR_DB_USER"));
        ds.setPassword(System.getenv().getOrDefault("DB_PASSWORD", "YOUR_DB_PASSWORD"));
        return ds;
    }

    @Bean("jdbcTemplate")
    public JdbcTemplate getTemplate()
    {
        JdbcTemplate jdbcTemplate=new JdbcTemplate();
        jdbcTemplate.setDataSource(getDataSource());
        return jdbcTemplate;
    }
    @Bean("studentDao")
    public StudentDao getStudentDao() {
        StudentDaoImp studentDao = new StudentDaoImp() ;
        studentDao.setJdbcTemplate(getTemplate());
        return studentDao;
    }


}
