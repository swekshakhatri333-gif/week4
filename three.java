package week4;
class Animal3 {
    String name;

    Animal3(String name) {
        this.name = name;
    }
}

class Dog3 extends Animal3 {
    Dog3(String name) {
        super(name);
    }

    void show() {
        System.out.println("Dog name: " + name);
    }
}

public class three  {
    public static void main(String[] args) {
        Dog3 d = new Dog3("Brownie");
        d.show();
    }
}