🎓 Student Management System in Java

A console-based Student Management System developed using Java. This project demonstrates Java Methods, Collections Framework, Exception Handling, and File Handling through a practical application.

🚀 Project Overview

The Student Management System allows users to manage student records efficiently through a menu-driven console application.

Users can add, view, search, update, and delete student information. Student records are stored in a text file so that data can be loaded again when the application restarts.

✨ Features
➕ Add new student records
📋 Display all student records
🔍 Search students by ID
✏️ Update student information
🗑️ Delete student records
🚫 Prevent duplicate student IDs
💾 Save student records in a text file
📂 Load student records automatically
⚠️ Handle invalid inputs and exceptions
🛠️ Technologies Used
Programming Language: Java
IDE: VS Code / IntelliJ IDEA / Eclipse
Collections Framework:
ArrayList
HashMap
HashSet
Exception Handling:
try-catch
throw
throws
Custom Exceptions
File Handling:
FileReader
FileWriter
BufferedReader
BufferedWriter
📚 Java Concepts Implemented
Concept	Application
Methods	Separate operations into reusable methods
Parameter Passing	Pass student details to methods
Method Overloading	Multiple ways to add students
Variable Scope	Local and instance variables
ArrayList	Store student records
HashMap	Search students using ID
HashSet	Ensure unique student IDs
Exception Handling	Handle runtime and input errors
Custom Exception	StudentNotFoundException
File Handling	Read and write student records
📁 Project Structure
text
Student-Management-System-Java/
│
├── src/
│   ├── Main.java
│   ├── Student.java
│   ├── StudentManager.java
│   └── StudentNotFoundException.java
│
├── data/
│   └── students.txt
│
├── README.md
└── .gitignore

⚙️ Installation and Setup
1. Clone the Repository
bash
git clone YOUR_GITHUB_REPOSITORY_URL

2. Navigate to Project Folder
bash
cd Student-Management-System-Java

3. Compile Java Files
bash
javac -d out src/*.java

4. Run the Application
bash
java -cp out Main


Prerequisite: Java JDK 8 or above.

🖥️ Application Menu
text
================================
   STUDENT MANAGEMENT SYSTEM
================================

1. Add Student
2. Display Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit

Enter your choice:

📄 Sample Student Records

The students.txt file stores student information in CSV-style format.

text

101,Rahul,21,Java,85.5

102,Priya,22,Python,91.0

103,Amit,20,Web Development,78.5

104,Sneha,21,Data Science,95.0


🎯 Learning Objectives

Through this project, I practiced:

Writing reusable Java methods.
Understanding method overloading and variable scope.
Working with Java Collections Framework.
Implementing exception handling.
Creating and using custom exceptions.
Performing file reading and writing.
Developing a practical menu-driven Java application.
🔮 Future Improvements
Add a graphical user interface using Java Swing.
Integrate MySQL database connectivity.
Add student login and authentication.
Generate student performance reports.
Add sorting and filtering options.
👨‍💻 Author

Ashish Kumar


If you find this project useful, consider giving this repository a star!

Built with ❤️ using Java
