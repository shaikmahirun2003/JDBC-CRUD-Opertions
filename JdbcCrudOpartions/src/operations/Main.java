package operations;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentDao dao = new StudentDao();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== JDBC CRUD MENU =====");
            System.out.println("1. Create Database & Table");
            System.out.println("2. Insert Student");
            System.out.println("3. View Students");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    dao.createDatabaseAndTable();
                    break;

                case 2:
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Enter email: ");
                    String email = sc.next();
                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    dao.insertStudent(new Student(name, email, age));
                    break;

                case 3:
                    List<Student> list = dao.getAllStudents();
                    System.out.println("\nID | NAME | EMAIL | AGE");
                    for (Student s : list) {
                        System.out.println(s);
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to update: ");
                    int idU = sc.nextInt();
                    System.out.print("Enter new name: ");
                    String n = sc.next();
                    System.out.print("Enter new email: ");
                    String e = sc.next();
                    System.out.print("Enter new age: ");
                    int a = sc.nextInt();
                    dao.updateStudent(new Student(idU, n, e, a));
                    break;

                case 5:
                    System.out.print("Enter ID to delete: ");
                    int idD = sc.nextInt();
                    dao.deleteStudent(idD);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}
