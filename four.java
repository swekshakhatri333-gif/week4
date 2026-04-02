package week4;
class Person {
    protected String address = "Biratnagar";
}

class Employee extends Person {
    String dept = "IT";

    void display() {
        System.out.println("Address: " + address);
        System.out.println("Department: " + dept);
    }
}

public class four {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.display();
    }
}