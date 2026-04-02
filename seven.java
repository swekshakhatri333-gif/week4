package week4;
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    double add(double a, double b, double c) {
        return a + b + c;
    }
}

public class seven  {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println(c.add(5, 10));
        System.out.println(c.add(10, 11, 12));
        System.out.println(c.add(12.5, 2.2));
        System.out.println(c.add(1, 2.2, 3));
    }
}