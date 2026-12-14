// // What is Abstraction in Java?
// // Definition:

// // Abstraction is an OOP concept that hides internal implementation details and shows only essential functionality to the user.

// // How to achieve Abstraction in Java?
// // Java provides two ways to achieve abstraction:
// // 1. Abstract Class
// // 2. Interface

// // Abstract Class
// // Theory
// // An abstract class is a class declared using the abstract keyword.

// // Important points:
// // 1. We cannot create an object of an abstract class.
// // 2. It can contain abstract methods.
// // 3. It can contain normal methods.
// // 4. It can contain constructors.
// // 5. It can contain variables.
// // 6. Child classes must implement inherited abstract methods unless they are also abstract.

// abstract class Animal {

//     abstract void sound();

// }

// class Dog extends Animal {

//     void sound() {
//         System.out.println("Dog barks");
//     }
// }

// public class abstraction {

//     public static void main(String[] args) {

//         Dog d = new Dog();

//         d.sound();
//     }
// }




//Interface in Java
// Theory
// An interface is a blueprint of a class.

// It defines a contract that implementing classes must follow.

// We use the interface keyword.

// Important points:
// 1. We cannot create an interface object.
// 2. A class uses implements to implement an interface.
// 3. Interface methods are implicitly public and abstract (for ordinary abstract methods).
// 4. Interface variables are implicitly public static final.
// 5. A class can implement multiple interfaces.
// 6. Interfaces can also contain default and static methods

interface Animal {

    void sound();

}

class Dog implements Animal {

    public void sound() {
        System.out.println("Dog barks");
    }
}

public class abstraction{

    public static void main(String[] args) {

        Dog d = new Dog();

        d.sound();
    }
}




// Encapsulation
// What is Encapsulation?
// Encapsulation means wrapping data and methods together into a single unit.

// In Java, we commonly implement encapsulation using:
// - private variables.
// - public getter methods.
// - public setter methods.


// class Student {
//     private String name;
//     private int age;

//     public void display(String n, int a) {
//         name = n;
//         age = a;

//         System.out.println("Name: " + name);
//         System.out.println("Age: " + age);
//     }
// }

// public class encapsulation {
//     public static void main(String[] args) {

//         Student s1 = new Student();

//         s1.display("Vamshi", 25);
//     }
// }


class Bank{
    private String name;
    private int balance;

    //set method
    public  void setName(String name){
        this.name = name;
    }

    public void  setBalance(int balance){
        this.balance =balance;
    }

    //get method
    public  String getName(){
        return name;
    }

    public int getBalance(){
        return  balance;
    }
}

    public class encapsulation {
    public static void main(String[] args) {
         Bank n1 = new Bank();
        // Set values
        n1.setName("Vamshi");
        n1.setBalance(25);
        // Gett values
        System.out.println("Name: " + n1.getName());
        System.out.println("Balance: " + n1.getBalance());
    }
}



//What is Inheritance in Java?
// Inheritance is an OOP concept in which one class acquires the properties (variables) and behaviors (methods) of another class.

// A child class can reuse the code of a parent class without writing it again.
// - Parent class = Superclass / Base class.
// - Child class = Subclass / Derived class.
// - extends = Keyword used to inherit a class.


// class Animal {

//     void eat() {
//         System.out.println("Animal is eating");
//     }

//     void sleep() {
//         System.out.println("Animal is sleeping");
//     }
// }

// class Dog extends Animal {

//     void bark() {
//         System.out.println("Dog is barking");
//     }
// }

// public class inheritance {

//     public static void main(String[] args) {

//         Dog d = new Dog();

//         // Parent class methods
//         d.eat();
//         d.sleep();

//         // Child class method
//         d.bark();
//     }
// }




class Student {

    void writing() {
        System.out.println("Student is writing");
    }

    void eating() {
        System.out.println("Student is eating");
    }

    void exam() {
        System.out.println("Student is writing exam");
    }
}

class CollegeStudent extends Student {

    void playing() {
        System.out.println("College student is playing");
    }
}

public class inheritance {

    public static void main(String[] args) {

        CollegeStudent s = new CollegeStudent();

        // Parent class methods
        s.writing();
        s.eating();
        s.exam();

        // Child class method
        s.playing();
    }
}



// 1. What is Polymorphism?
// Polymorphism means one thing having many forms.

// In Java:
// - Poly = Many
// - Morphism = Forms
// It means the same method or object can behave differently in different situations.

// Types of Polymorphism in Java
// There are two types:
// Compile-time Polymorphism
// Same method name but different parameters.

// 2. Runtime Polymorphism
// Child class provides its own implementation of the parent class method.

// 1.Method Overloading
// Definition
// When multiple methods have the same name but different parameters within the same class, it is called method overloading.

//ex:
// class Calculator {
//     // Two parameters
//     void add(int a, int b) {
//         System.out.println(a + b);
//     }

//     // Three parameters
//     void add(int a, int b, int c) {
//         System.out.println(a + b + c);
//     }

//     // Two double parameters
//     void add(double a, double b) {
//         System.out.println(a + b);
//     }
// }

// public class polymorphism {
//     public static void main(String[] args) {

//         Calculator c = new Calculator();

//         c.add(10, 20);
//         c.add(10, 20, 30);
//         c.add(10.5, 20.5);
//     }
// }

// Runtime Polymorphism (Method Overriding)
// Definition
// When a child class provides its own implementation of a method that is already defined in its parent class, it is called method overriding.

class Animal {

    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class polymorphism {

    public static void main(String[] args) {

        Animal a;

        a = new Dog();
        a.sound();

        a = new Cat();
        a.sound();
    }
}
