package springboot_jsp.practice;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserRepository extends CrudRepository<User, Integer> {

    // ================= BASIC CRUD =================

    // save one
    // save(user)

    // save multiple
    // saveAll(users)

    // find all
    // findAll()

    // find by id
    // findById(id)

    // delete by id
    // deleteById(id)

    // delete object
    // delete(user)

    // delete all
    // deleteAll()

    // check id
    // existsById(id)

    // count records
    // count()


    // ================= DERIVED QUERY =================

    // find by name
    List<User> findByName(String name);

    // find by email
    List<User> findByEmail(String email);

    // name AND email
    List<User> findByNameAndEmail(String name, String email);

    // name OR email
    List<User> findByNameOrEmail(String name, String email);

    // name contains given text
    List<User> findByNameContaining(String name);

    // name starts with given text
    List<User> findByNameStartingWith(String name);

    // name ends with given text
    List<User> findByNameEndingWith(String name);

    // ignore uppercase/lowercase
    List<User> findByNameIgnoreCase(String name);

    // sort by name
    List<User> findByNameContainingOrderByNameAsc(String name);

    List<User> findByNameContainingOrderByNameDesc(String name);

    // id greater than
    List<User> findByIdGreaterThan(Integer id);

    // id less than
    List<User> findByIdLessThan(Integer id);

    // id between
    List<User> findByIdBetween(Integer start, Integer end);

    // id in given list
    List<User> findByIdIn(List<Integer> ids);

    // name is not
    List<User> findByNameNot(String name);

    // name is null
    List<User> findByNameIsNull();

    // name is not null
    List<User> findByNameIsNotNull();


    // ================= JPQL @QUERY =================

    @Query("select u from User u where u.name = :name")
    List<User> searchByName(@Param("name") String name);


    @Query("select u from User u where u.email = :email")
    List<User> searchByEmail(@Param("email") String email);


    @Query("select u from User u where u.name = :name and u.email = :email")
    List<User> searchByNameAndEmail(
            @Param("name") String name,
            @Param("email") String email
    );


    @Query("select u from User u where u.name like %:name%")
    List<User> searchByNameLike(@Param("name") String name);


    // ================= JPQL SORTING =================

    @Query("select u from User u order by u.name asc")
    List<User> findUsersByNameAscending();


    @Query("select u from User u order by u.name desc")
    List<User> findUsersByNameDescending();


    // ================= NATIVE SQL =================

    @Query(
            value = "select * from user where name = :name",
            nativeQuery = true
    )
    List<User> searchUsingNativeQuery(
            @Param("name") String name
    );


    // ================= UPDATE =================

    @Modifying
    @Transactional
    @Query("update User u set u.name = :name where u.id = :id")
    int updateName(
            @Param("id") Integer id,
            @Param("name") String name
    );


    @Modifying
    @Transactional
    @Query("""
            update User u
            set u.name = :name, u.email = :email
            where u.id = :id
            """)
    int updateUser(
            @Param("id") Integer id,
            @Param("name") String name,
            @Param("email") String email
    );


    // ================= DELETE =================

    @Modifying
    @Transactional
    @Query("delete from User u where u.name = :name")
    int deleteByName(
            @Param("name") String name
    );


    @Modifying
    @Transactional
    @Query("delete from User u where u.id = :id")
    int deleteUserById(
            @Param("id") Integer id
    );
}