// Name: Thomas Guilfoyle
// Student Number: C00303591
// Course: Software Development Y2
// Module: Object Oriented Software Development
// Lab 6
// Date: 7/11/2025
// Class: Teacher

package lab6;

public class Teacher extends Person {
    // Variables
    private int numCourses;
    private String[] courses;
    private static final int MAX_COURSES = 30;

    // Constructor
    public Teacher(String name, String address) {
        super(name, address);
        numCourses = 0;
        courses = new String[MAX_COURSES];
    }

    // toString
    public String toString() {
        return "Teacher: " + super.toString();
    }

    // Add a course
    public boolean addCourse(String course) {
        // check if already exists
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equals(course)) {
                return false; // course already added
            }
        }
        courses[numCourses] = course;
        numCourses++;
        return true;
    }

    // Remove a course
    public boolean removeCourse(String course) {
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equals(course)) {
                // shift elements to the left
                for (int j = i; j < numCourses - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                numCourses--;
                return true;
            }
        }
        return false; // course not found
    }
}
