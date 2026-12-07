
import java.io.*;
import java.util.*;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();
    private HashMap<Integer, Student> studentMap = new HashMap<>();
    private HashSet<Integer> studentIds = new HashSet<>();

    private final String FILE_PATH = "data/students.txt";

    // Load students from file
    public StudentManager() {
        loadStudents();
    }

    // Add student
    public void addStudent(Student student) {

        if (studentIds.contains(student.getId())) {
            System.out.println("Error: Student ID already exists!");
            return;
        }

        students.add(student);
        studentMap.put(student.getId(), student);
        studentIds.add(student.getId());

        saveStudents();

        System.out.println("Student added successfully!");
    }

    // Method overloading
    public void addStudent(int id, String name, int age,
                           String course, double marks) {

        Student student = new Student(
                id, name, age, course, marks
        );

        addStudent(student);
    }

    // Display all students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n===== STUDENT RECORDS =====");

        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Search student by ID
    public Student searchStudent(int id)
            throws StudentNotFoundException {

        Student student = studentMap.get(id);

        if (student == null) {
            throw new StudentNotFoundException(
                    "Student with ID " + id + " not found!"
            );
        }

        return student;
    }

    // Update student
    public void updateStudent(int id, String name,
                              int age, String course,
                              double marks)
            throws StudentNotFoundException {

        Student student = searchStudent(id);

        student.setName(name);
        student.setAge(age);
        student.setCourse(course);
        student.setMarks(marks);

        saveStudents();

        System.out.println("Student updated successfully!");
    }

    // Delete student
    public void deleteStudent(int id)
            throws StudentNotFoundException {

        Student student = searchStudent(id);

        students.remove(student);
        studentMap.remove(id);
        studentIds.remove(id);

        saveStudents();

        System.out.println("Student deleted successfully!");
    }

    // Save students into file
    public void saveStudents() {

        File file = new File(FILE_PATH);

        try {
            File parent = file.getParentFile();

            if (parent != null) {
                parent.mkdirs();
            }

            try (BufferedWriter writer =
                         new BufferedWriter(new FileWriter(file))) {

                for (Student student : students) {
                    writer.write(student.toFileString());
                    writer.newLine();
                }
            }

        } catch (IOException e) {
            System.out.println("File saving error: " + e.getMessage());
        }
    }

    // Load students from file
    public void loadStudents() {

        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    Student student =
                            Student.fromFileString(line);

                    if (studentIds.add(student.getId())) {
                        students.add(student);
                        studentMap.put(student.getId(), student);
                    }

                } catch (IllegalArgumentException e) {
                    System.out.println(
                            "Skipping invalid record: " + line
                    );
                }
            }

        } catch (IOException e) {
            System.out.println("File reading error: " + e.getMessage());
        }
    }
}
