package week4;
class Parent {
    private int a = 5;
    protected int b = 10;
    public int c = 15;
}

class Child extends Parent {
    void show() {
        System.out.println(b);
        System.out.println(c);
    }
}

public class five  {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.show();
    }
}