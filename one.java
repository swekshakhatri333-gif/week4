package week4;
class Animal {
    String name;
    int age;

    Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name + " " + age);
    }
}

class Dog extends Animal {
    String breed;

    Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    void show() {
        display();
        System.out.println("Breed: " + breed);
    }
}

public class one {
    public static void main(String[] args) {
        Dog d = new Dog("brownie", 3, "golden retriver");
        d.show();
    }
}