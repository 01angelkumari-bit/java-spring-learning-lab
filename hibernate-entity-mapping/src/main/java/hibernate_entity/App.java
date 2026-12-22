package hibernate_entity;

import hibernate_util.hibernate_utility;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class App {

    public static void main(String[] args) {

        System.out.println("hello world");

        // Student
        Student student = new Student();

        student.setName("ashmitaa");
        student.setCollege("bv");
        student.setFather_name("arvind shaw");
        student.setPhone("8426099426");
        student.setAbout("hi,i am btech cs ai student");


        // Get Hibernate Session
        Session session = hibernate_utility.getSession();

        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            // Save student
            session.persist(student);

            // Commit transaction
            transaction.commit();

            System.out.println("Student saved successfully!");

        }
        catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();

        }

        finally {

            session.close();
        }
    }


    // get by id
    public static Student getById(long id) {

        Session session = hibernate_utility.getSession();

        try {

            Student student = session.get(Student.class, id);

            return student;
        }
        catch (Exception e) {

            e.printStackTrace();
            return null;
        }
        finally {

            session.close();
        }
    }

    // update
    public static Student updateStudent(long id) {

        Session session = hibernate_utility.getSession();

        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            // Get old student data
            Student old_student = session.get(Student.class, id);

            if (old_student != null) {

                // Update old student data
                old_student.setName("new name");
                old_student.setCollege("new college");
                old_student.setFather_name("new father name");
                old_student.setPhone("new phone");
                old_student.setAbout("new about");

                transaction.commit();

                return old_student;
            }

            System.out.println("Student not found!");

        }
        catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }

        finally {

            session.close();
        }

        return null;
    }

    // delete
    public static void deleteStudent(long id) {

        Session session = hibernate_utility.getSession();

        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            // Get old student data
            Student student = session.get(Student.class, id);

            if (student != null) {

                // Delete student
                session.remove(student);

                transaction.commit();

                System.out.println("Student deleted successfully!");

            }
            else {

                System.out.println("Student not found!");

            }

        }
        catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();

        }
        finally {

            session.close();
        }

    }

}