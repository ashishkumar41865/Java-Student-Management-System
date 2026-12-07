
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        int choice = 0;

        System.out.println("================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("================================");

        do {

            System.out.println("\n1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            try {
                System.out.print("\nEnter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = Double.parseDouble(sc.nextLine());

                        if (id <= 0 || age <= 0 ||
                                marks < 0 || marks > 100 ||
                                name.trim().isEmpty() ||
                                course.trim().isEmpty()) {
                            System.out.println("Invalid student details!");
                            break;
                        }

                        manager.addStudent(
                                id, name, age, course, marks
                        );
                        break;

                    case 2:
                        manager.displayStudents();
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        int searchId =
                                Integer.parseInt(sc.nextLine());

                        System.out.println(
                                manager.searchStudent(searchId)
                        );
                        break;

                    case 4:
                        System.out.print("Enter Student ID: ");
                        int updateId =
                                Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Age: ");
                        int newAge =
                                Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Course: ");
                        String newCourse = sc.nextLine();

                        System.out.print("Enter New Marks: ");
                        double newMarks =
                                Double.parseDouble(sc.nextLine());

                        if (newAge <= 0 || newMarks < 0 ||
                                newMarks > 100 ||
                                newName.trim().isEmpty() ||
                                newCourse.trim().isEmpty()) {
                            System.out.println("Invalid student details!");
                            break;
                        }

                        manager.updateStudent(
                                updateId, newName, newAge,
                                newCourse, newMarks
                        );
                        break;

                    case 5:
                        System.out.print("Enter Student ID: ");
                        int deleteId =
                                Integer.parseInt(sc.nextLine());

                        manager.deleteStudent(deleteId);
                        break;

                    case 6:
                        System.out.println(
                                "Thank you for using Student Management System!"
                        );
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println(
                        "Please enter valid numeric input!"
                );

            } catch (StudentNotFoundException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {
                System.out.println(
                        "Unexpected error: " + e.getMessage()
                );
            }

        } while (choice != 6);

        sc.close();
    }
}
