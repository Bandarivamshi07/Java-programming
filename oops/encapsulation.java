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
