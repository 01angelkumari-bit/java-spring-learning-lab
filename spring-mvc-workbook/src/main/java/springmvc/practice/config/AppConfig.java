package springmvc.practice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@ComponentScan(basePackages = "springmvc")
@EnableTransactionManagement
public class AppConfig {

    // 1. Database connection
    @Bean
    public DataSource dataSource() {

        DriverManagerDataSource ds = new DriverManagerDataSource();

        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setUrl("jdbc:mysql://localhost:3306/YOUR_DATABASE");
        ds.setUsername(System.getenv().getOrDefault("DB_USERNAME", "YOUR_DB_USER"));
        ds.setPassword(System.getenv().getOrDefault("DB_PASSWORD", "YOUR_DB_PASSWORD"));

        return ds;
    }

    // 2. Hibernate SessionFactory
    @Bean
    public LocalSessionFactoryBean sessionFactory() {

        LocalSessionFactoryBean factory =
                new LocalSessionFactoryBean();

        // Database connection
        factory.setDataSource(dataSource());

        // Package containing @Entity classes
        factory.setPackagesToScan("springmvc.user");

        // Hibernate properties
        Properties properties = new Properties();

        properties.setProperty(
                "hibernate.dialect",
                "org.hibernate.dialect.MySQL8Dialect"
        );

        properties.setProperty(
                "hibernate.show_sql",
                "true"
        );

        properties.setProperty(
                "hibernate.format_sql",
                "true"
        );

        properties.setProperty(
                "hibernate.hbm2ddl.auto",
                "update"
        );

        factory.setHibernateProperties(properties);

        return factory;
    }

    // 3. Transaction Manager
    @Bean
    public HibernateTransactionManager transactionManager() {

        HibernateTransactionManager transactionManager =
                new HibernateTransactionManager();

        transactionManager.setSessionFactory(
                sessionFactory().getObject()
        );

        return transactionManager;
    }

    // 4. HibernateTemplate
    @Bean
    public HibernateTemplate hibernateTemplate() {

        HibernateTemplate template =
                new HibernateTemplate();

        template.setSessionFactory(
                sessionFactory().getObject()
        );

        return template;
    }
}