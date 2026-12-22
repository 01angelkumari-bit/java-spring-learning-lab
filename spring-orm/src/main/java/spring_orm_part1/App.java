package spring_orm_part1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import spring_orm_dao.StudentDao;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        try {

            // Start Spring
            ApplicationContext context =
                    new ClassPathXmlApplicationContext("config.xml");

            // Get DAO object from Spring
            StudentDao studentDao =
                    context.getBean("studentDao", StudentDao.class);

            Scanner sc = new Scanner(System.in);

            while (true) {

                System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Student");
                System.out.println("2. Display All Students");
                System.out.println("3. Get Student By ID");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        try {
                            System.out.print("Enter student id: ");
                            int id = sc.nextInt();

                            sc.nextLine();

                            System.out.print("Enter student name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter student city: ");
                            String city = sc.nextLine();

                            Student student = new Student();

                            student.setId(id);
                            student.setS_name(name);
                            student.setS_city(city);

                            studentDao.insert(student);

                            System.out.println("Student added successfully.");

                        } catch (Exception e) {
                            System.out.println("Error while adding student.");
                            System.out.println(e.getMessage());
                        }

                        break;


                    case 2:

                        try {
                            List<Student> students =
                                    studentDao.getAllStudents();

                            System.out.println("\n===== ALL STUDENTS =====");

                            for (Student s : students) {
                                System.out.println(s);
                            }

                        } catch (Exception e) {
                            System.out.println("Error while displaying students.");
                            System.out.println(e.getMessage());
                        }

                        break;


                    case 3:

                        try {
                            System.out.print("Enter student id: ");
                            int searchId = sc.nextInt();

                            Student s =
                                    studentDao.getStudent(searchId);

                            if (s != null) {
                                System.out.println(s);
                            } else {
                                System.out.println("Student not found.");
                            }

                        } catch (Exception e) {
                            System.out.println("Error while finding student.");
                            System.out.println(e.getMessage());
                        }

                        break;


                    case 4:

                        try {
                            System.out.print("Enter student id to update: ");
                            int updateId = sc.nextInt();

                            sc.nextLine();

                            System.out.print("Enter new name: ");
                            String newName = sc.nextLine();

                            System.out.print("Enter new city: ");
                            String newCity = sc.nextLine();

                            studentDao.updateStudent(
                                    updateId,
                                    newName,
                                    newCity
                            );

                            System.out.println("Student updated successfully.");

                        } catch (Exception e) {
                            System.out.println("Error while updating student.");
                            System.out.println(e.getMessage());
                        }

                        break;


                    case 5:

                        try {
                            System.out.print("Enter student id to delete: ");
                            int deleteId = sc.nextInt();

                            studentDao.deleteStudent(deleteId);

                            System.out.println("Student deleted successfully.");

                        } catch (Exception e) {
                            System.out.println("Error while deleting student.");
                            System.out.println(e.getMessage());
                        }

                        break;


                    case 6:

                        System.out.println("Application closed.");
                        sc.close();
                        return;


                    default:

                        System.out.println("Invalid choice.");
                }
            }

        } catch (Exception e) {

            System.out.println("Application failed to start.");
            System.out.println(e.getMessage());
        }
    }
}