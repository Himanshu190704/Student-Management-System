package com.himanshu;

import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class App {

    private static void displayMenu() {
        System.out.println("\n===== Student Management System =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student By ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Search Student By Name");
        System.out.println("7. Search Student By Course");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getMenuChoice(Scanner sc) {
        int choice = sc.nextInt();
        sc.nextLine();
        return choice;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();
        int choice;
        do {
            displayMenu();
            try {
                choice = getMenuChoice(sc);
                if (choice < 1 || choice > 8) {
                    System.out.println("Invalid choice! Please select between 1 and 8.");
                } else {

                    switch (choice) {
                        case 1: {
                            String name = getValidName(sc);

                            String course = getValidCourse(sc);

                            try {
                                Student student = new Student(name, course);
                                boolean added = dao.addStudent(student);

                                if (added) {
                                    System.out.println("Student Added Successfully!");
                                } else {
                                    System.out.println("Add Failed!");
                                }
                            } catch (SQLException e) {
                                handleDatabaseError(e);
                            }

                            break;
                        }
                        case 2: {
                            try {
                                List<Student> students = dao.getAllStudents();

                                if (students.isEmpty()) {
                                    System.out.println("No students found!");
                                } else {
                                    for (Student s : students) {
                                        System.out.println(s);
                                    }
                                }
                            } catch (SQLException e) {
                                handleDatabaseError(e);
                            }

                            break;
                        }
                        case 3: {
                            int id = getValidStudentId(sc);

                            try {
                                Student s = dao.getStudentById(id);

                                if (s != null) {
                                    System.out.println(s);
                                } else {
                                    System.out.println("Student Not Found!");
                                }

                            } catch (SQLException e) {
                                handleDatabaseError(e);
                            }

                            break;
                        }

                        case 4: {
                            int id = getValidStudentId(sc);
                            try {
                                Student existingStudent = dao.getStudentById(id);

                                if (existingStudent == null) {
                                    System.out.println("Student not found!");
                                    break;
                                }

                                System.out.println("Current Student: " + existingStudent);
                                // Name Update
                                System.out.print("Enter new name (press Enter to keep current): ");
                                String newName = sc.nextLine();

                                if (newName.isBlank()) {
                                    newName = existingStudent.getName();
                                } else {
                                    newName = validateName(newName, sc);
                                }

                                // Course Update
                                System.out.print("Enter new course (press Enter to keep current): ");
                                String newCourse = sc.nextLine();

                                if (newCourse.isBlank()) {
                                    newCourse = existingStudent.getCourse();
                                } else {
                                    newCourse = validateCourse(newCourse, sc);
                                }

                                if (newName.equals(existingStudent.getName())
                                        && newCourse.equals(existingStudent.getCourse())) {
                                    System.out.println("Nothing to update!");
                                    break;
                                }

                                Student updatedStudent = new Student(id, newName, newCourse);
                                boolean updated = dao.updateStudent(updatedStudent);

                                if (updated) {
                                    System.out.println("Student Updated Successfully!");
                                } else {
                                    System.out.println("Update Failed!");
                                }

                            } catch (SQLException e) {
                                handleDatabaseError(e);
                            }

                            break;
                        }

                        case 5: {
                            int id = getValidStudentId(sc);

                            try {
                                Student existingStudent = dao.getStudentById(id);

                                if (existingStudent == null) {
                                    System.out.println("Student Not Found!");
                                } else {
                                    System.out.println("Current Student Details:");
                                    System.out.println(existingStudent);

                                    System.out.print("Are you sure you want to delete this student? (yes/no): ");
                                    String confirm = sc.nextLine();

                                    if (confirm.equalsIgnoreCase("yes")) {
                                        boolean deleted = dao.deleteStudent(id);

                                        if (deleted) {
                                            System.out.println("Student Deleted Successfully!");
                                        } else {
                                            System.out.println("Deletion Failed!");
                                        }
                                    } else {
                                        System.out.println("Deletion cancelled!");
                                    }
                                }

                            } catch (SQLException e) {
                                handleDatabaseError(e);
                            }

                            break;
                        }

                        case 6: {
                            System.out.print("Enter Student Name :");
                            String name = sc.nextLine().trim();

                            if (name.isBlank()) {
                                System.out.println("Student Name shouldn't be Blank");
                            } else {

                                try {
                                    List<Student> students = dao.getStudentsByName(name);

                                    if (!students.isEmpty()) {
                                        for (Student student : students) {
                                            System.out.println(student);
                                        }
                                    } else {
                                        System.out.println("Student Not Found!");
                                    }
                                } catch (SQLException e) {
                                    handleDatabaseError(e);
                                }
                            }

                            break;

                        }
                        case 7: {
                            System.out.print("Enter Course Name to search: ");
                            String course = sc.nextLine().trim();

                            if (course.isBlank()) {
                                System.out.println("Course name cannot be blank!");
                                break;
                            }
                            try {
                                List<Student> students = dao.getStudentsByCourse(course);

                                if (students.isEmpty()) {
                                    System.out.println("No students found for this course!");
                                } else {
                                    System.out.println("Students found:");
                                    for (Student student : students) {
                                        System.out.println(student);
                                    }
                                }

                            } catch (SQLException e) {
                                handleDatabaseError(e);
                            }
                            break;
                        }

                        case 8:
                            System.out.println("Thank You!");
                            break;

                        default:
                            System.out.println("Invalid Choice !");
                    }

                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid numeric choice!");
                sc.nextLine();
                choice = 0;
            }
        }

        while (choice != 8);

        sc.close();
    }

    private static void handleDatabaseError(SQLException e) {
        System.out.println("Database Error! " + e.getMessage());
    }

    private static int getValidStudentId(Scanner sc) {

        while (true) {
            System.out.print("Enter Student ID: ");

            try {
                int id = sc.nextInt();
                sc.nextLine();

                if (id > 0) {
                    return id;
                }

                System.out.println("Student ID must be greater than 0!");

            } catch (InputMismatchException e) {
                System.out.println("Invalid ID! Please enter a number.");
                sc.nextLine();
            }
        }
    }

    private static String getValidName(Scanner sc) {
        String name = "";

        while (name.isBlank() || !name.matches("[a-zA-Z '-]+")) {
            System.out.print("Enter Name: ");
            name = sc.nextLine();

            if (name.isBlank()) {
                System.out.println("Name cannot be empty!");
            } else if (!name.matches("[a-zA-Z '-]+")) {
                System.out.println("Invalid name!");
            }
        }

        return name;
    }

    private static String getValidCourse(Scanner sc) {
        String course = "";

        while (course.isBlank() || !course.matches("[a-zA-Z0-9 .]+")) {
            System.out.print("Enter Course: ");
            course = sc.nextLine();

            if (course.isBlank()) {
                System.out.println("Course cannot be empty!");
            } else if (!course.matches("[a-zA-Z0-9 .]+")) {
                System.out.println("Invalid course! Only letters, numbers, spaces, and dots (.) are allowed.");
            }
        }

        return course;
    }

    private static String validateName(String name, Scanner sc) {
        while (name.isBlank() || !name.matches("[a-zA-Z '-]+")) {
            System.out.print("Invalid name! Enter again: ");
            name = sc.nextLine().trim();
        }
        return name;
    }

    private static String validateCourse(String course, Scanner sc) {
        while (course.isBlank() || !course.matches("[a-zA-Z0-9 .]+")) {
            System.out.print("Invalid course! Enter again: ");
            course = sc.nextLine().trim();
        }
        return course;
    }
}
