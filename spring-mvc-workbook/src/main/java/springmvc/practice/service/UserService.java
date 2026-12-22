package springmvc.practice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import springmvc.practice.Dao.UserDao;
import springmvc.practice.user.User;

@Service
public class UserService {

    @Autowired
    private UserDao userDao;


    @Transactional
    public int createUser(User user) {

        return this.userDao.saveUser(user);
    }
}