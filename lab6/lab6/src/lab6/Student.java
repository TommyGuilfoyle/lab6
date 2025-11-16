// Name: Thomas Guilfoyle
// Student Number: C00303591
// Course: Software Development Y2
// Module: Object Oriented Software Development
// Lab 6
// Date: 7/11/2025
// Class: Student

package lab6;

public class Student extends Person {
   // Variables
   private int numCourses;              // number of courses taken so far
   private String[] courses;            // course codes
   private int[] grades;                // grades for each course
   private static final int MAX_COURSES = 30;   // maximum number of courses allowed
   
   // Constructor
   public Student(String name, String address) {
      super(name, address);
      numCourses = 0;
      courses = new String[MAX_COURSES];
      grades = new int[MAX_COURSES];
   }

   // toString
   public String toString() {
      return "Student: " + super.toString();
   }

   // Add a course and grade
   public void addCourseGrade(String course, int grade) {
      courses[numCourses] = course;
      grades[numCourses] = grade;
      numCourses++;
   }

   // Print all courses and grades
   public void printGrades() {
      System.out.print(toString());
      for (int i = 0; i < numCourses; i++) {
         System.out.print(" " + courses[i] + ":" + grades[i]);
      }
      System.out.println();
   }

   // Calculate average grade
   public double getAverageGrade() {
      int sum = 0;
      for (int i = 0; i < numCourses; i++) {
         sum += grades[i];
      }
      return (double) sum / numCourses;
   }
}
