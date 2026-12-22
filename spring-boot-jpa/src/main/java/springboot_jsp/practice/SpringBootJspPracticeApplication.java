package springboot_jsp.practice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class SpringBootJspPracticeApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(SpringBootJspPracticeApplication.class, args);

        UserRepository ur = context.getBean(UserRepository.class);


        // save one
        User user1 = new User();
        user1.setName("Angel");
        user1.setEmail("angel@gmail.com");

        ur.save(user1);


        // save multiple
        User user2 = new User();
        user2.setName("Rahul");
        user2.setEmail("rahul@gmail.com");

        User user3 = new User();
        user3.setName("Priya");
        user3.setEmail("priya@gmail.com");

        User user4 = new User();
        user4.setName("Aman");
        user4.setEmail("aman@gmail.com");

        List<User> users = List.of(user2, user3, user4);

        ur.saveAll(users);


        // find all
        Iterable<User> allUsers = ur.findAll();

        allUsers.forEach(user -> {
            System.out.println(user);
        });


        // find by id
        //Optional<User> result = ur.findById(1);

        //if (result.isPresent()) {
        //    System.out.println(result.get());
        //}


        // find by id using orElse
        //User user = ur.findById(1).orElse(null);

        //if (user != null) {
           // System.out.println(user);
        //}


        // check id
        //boolean exists = ur.existsById(1);
        //System.out.println(exists);


        // count
        long count = ur.count();
        System.out.println(count);


        // update
        //User updateUser = ur.findById(1).orElse(null);

        //if (updateUser != null) {
        //    updateUser.setName("Angel Kumari");
        //    updateUser.setEmail("angel123@gmail.com");
         //   ur.save(updateUser);
        //}


        // delete by id
        //ur.deleteById(2);


        // delete object
        //User deleteUser = ur.findById(3).orElse(null);

        //if (deleteUser != null) {
          //  ur.delete(deleteUser);
        //}


        // delete multiple objects
        //List<User> deleteUsers = List.of(user2, user4);

        //ur.deleteAll(deleteUsers);


        // delete all
        // ur.deleteAll();
    }
}