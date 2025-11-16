// Name: Thomas Guilfoyle
// Student Number: C00303591
// Course: Software Development Y2
// Module: Object Oriented Software Development
// Lab 6
// Date: 7/11/2025
// Class: Person

package lab6;

public class Person {
	   // Variables
	   private String name;
	   private String address;
	   
	   // Constructors
	   public Person(String name, String address) {
	      this.name = name;
	      this.address = address;
	   }
	   
	   // Getters & Setters
	   public String getName() {
	      return name;
	   }
	   public String getAddress() {
	      return address;
	   }
	   //toString
	   public String toString() {
	      return name + "(" + address + ")";
	   }
	}