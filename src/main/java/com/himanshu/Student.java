package com.himanshu;

public class Student {

   private int id;
   private String name;
   private String course;

   // Constructor with all fields
   public Student(int id, String name, String course) {
      this.id = id;
      this.name = name;
      this.course = course;
   }

   // Constructor for adding a new student
   public Student(String name, String course) {
      this.name = name;
      this.course = course;
   }

   // Getters
   public int getId() {
      return id;
   }

   public String getName() {
      return name;
   }

   public String getCourse() {
      return course;
   }

   // Setters
   public void setId(int id) {
      this.id = id;
   }

   public void setName(String name) {
      this.name = name;
   }

   public void setCourse(String course) {
      this.course = course;
   }

   // String representation of Student object
   @Override
   public String toString() {
      return id + " | " + name + " | " + course;
   }
}

// public static void main(String[] args) {

// Student s1 = new Student(1, "Rahul", "MCA");
// Student s2 = new Student(2, "Aman", "BCA");
// System.out.println(s1.getName());
// s1.setName("Rohit");
// System.out.println(s1.getName());

// }
