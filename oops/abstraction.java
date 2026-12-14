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

// interface Animal {

//     void sound();

// }

// class Dog implements Animal {

//     public void sound() {
//         System.out.println("Dog barks");
//     }
// }

// public class abstraction{

//     public static void main(String[] args) {

//         Dog d = new Dog();

//         d.sound();
//     }
// }



interface Bank {

    void deposit();

    void withdraw();

    void checkBalance();
}

class SBI implements Bank {

    public void deposit() {
        System.out.println("SBI: Amount deposited successfully");
    }

    public void withdraw() {
        System.out.println("SBI: Amount withdrawn successfully");
    }

    public void checkBalance() {
        System.out.println("SBI: Your balance is 50000");
    }
}


public class abstraction {

    public static void main(String[] args) {

        Bank b = new SBI();

        b.deposit();
        b.withdraw();
        b.checkBalance();

    }
}

