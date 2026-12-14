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
