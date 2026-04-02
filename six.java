package week4;
final class FinalClass {
    void show() {
        System.out.println("Final class");
    }
}

class Parent6 {
    final void display() {
        System.out.println("Final method");
    }
}

class Child6 extends Parent6 {
}

public class six {
    public static void main(String[] args) {

        Parent6 p = new Parent6();
        p.display();

        FinalClass f = new FinalClass();
        f.show();
    }
}