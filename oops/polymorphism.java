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
