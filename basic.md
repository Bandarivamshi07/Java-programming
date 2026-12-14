1. What is a Class in Java?
A class is a blueprint or template used to create objects.

It defines:
1. Variables (Data / Properties)
2. Methods (Behavior / Actions)
3. Constructors (Object initialization)
4. Other members like nested classes, etc.

ex:
class Car {

    // Properties / Variables
    String brand;
    String color;
    int speed;

    // Method / Behavior
    void start() {
        System.out.println("Car is starting");
    }

    void stop() {
        System.out.println("Car is stopping");
    }
}

- Car → Class name.
- brand, color, speed → Instance variables.
- start() → Method.
- stop() → Method.

2. What is an Object in Java?
An object is an instance of a class.

A class defines what an object should contain, and an object represents an actual entity created using that class.

For example:
- Class: Car
- Object 1: BMW
- Object 2: Audi

ex:
class Car {

    String brand;
    String color;

    void start() {
        System.out.println(brand + " is starting");
    }
}

public class Main {

    public static void main(String[] args) {

        // Creating first object
        Car car1 = new Car();

        car1.brand = "BMW";
        car1.color = "Black";

        // Creating second object
        Car car2 = new Car();

        car2.brand = "Audi";
        car2.color = "White";

        System.out.println(car1.brand);
        System.out.println(car1.color);

        System.out.println(car2.brand);
        System.out.println(car2.color);

        car1.start();
        car2.start();
    }
}

understand the execution:
1. Car tells Java the type of reference.
2. car1 is the reference variable.
3. new creates an object.
4. Car() invokes the constructor.
5. The reference to the object is assigned to car1.


3. Class variables vs Instance variables vs Local variables
ex:
class Employee {

    // Instance variable
    String name;

    // Static / Class variable
    static String company = "Fidelity";

    void display() {

        // Local variable
        int salary = 40000;

        System.out.println(name);
        System.out.println(company);
        System.out.println(salary);
    }
}


4. What is a Constructor?
A constructor is a special member of a class used to initialize objects.

Important points:
- Constructor name must be the same as the class name.
- It does not have a return type.
- It executes when an object is created.
- Java provides a default constructor if you don't define any constructor.

ex:
class Student {
    Student() {
        System.out.println("Constructor called");
    }
}
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
    }
}


5. Parameterized constructor

ex:
class Student {
    String name;
    int age;
    Student(String n, int a) {
        name = n;
        age = a;
    }
    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Vamshi", 25);
        Student s2 = new Student("Rahul", 24);
        s1.display();
        s2.display();
    }
}


6. What is this?
this is a reference to the current object.

It is used to refer to the current object's instance variables, methods and constructors.

- this.name → Instance variable.
- name → Constructor parameter.
ex:
class Student {
    String name;
    int age;
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void display() {
        System.out.println(this.name);
        System.out.println(this.age);
    }
}
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Vamshi", 25);
        s1.display();
    }
}