package springmvc.practice.Dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;

import springmvc.practice.user.User;

@Repository
public class UserDao {

    @Autowired
    private HibernateTemplate hibernateTemplate;


    public int saveUser(User user) {

        int id = (Integer) this.hibernateTemplate.save(user);

        return id;
    }


    // Setter
    public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {

        this.hibernateTemplate = hibernateTemplate;
    }


    // Getter
    public HibernateTemplate getHibernateTemplate() {

        return hibernateTemplate;
    }
}