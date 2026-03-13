package java_oops;


//Parent class
class Animal {
 String name = "Animal";

 Animal() {
     System.out.println("Animal constructor called");
 }

 void sound() {
     System.out.println("Animal makes a sound");
 }
}

//Child class
class Dog extends Animal {
 String name = "Dog";

 Dog() {
     super();  // Calls parent class constructor
     System.out.println("Dog constructor called");
 }

 void displayNames() {
     System.out.println("Child name: " + name);
     System.out.println("Parent name: " + super.name);  // Access parent variable
 }

 void sound() {
     super.sound();  // Call parent method
     System.out.println("Dog barks");
 }
}

//Main class
public class inheritence {
 public static void main(String[] args) {
     Dog d = new Dog();
     d.displayNames();
     d.sound();
 }
}