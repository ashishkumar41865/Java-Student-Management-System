
public class Student {
    private int id;
    private String name;
    private int age;
    private String course;
    private double marks;

    public Student(int id, String name, int age,
                   String course, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.marks = marks;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public double getMarks() {
        return marks;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Name: " + name +
                " | Age: " + age +
                " | Course: " + course +
                " | Marks: " + marks;
    }

    // Convert student into file format
    public String toFileString() {
        return id + "," + name + "," + age +
                "," + course + "," + marks;
    }

    // Convert file data into Student object
    public static Student fromFileString(String line) {
        String[] data = line.split(",", -1);

        if (data.length != 5) {
            throw new IllegalArgumentException(
                "Invalid student record: " + line);
        }

        return new Student(
                Integer.parseInt(data[0]),
                data[1],
                Integer.parseInt(data[2]),
                data[3],
                Double.parseDouble(data[4])
        );
    }
}
